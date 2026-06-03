package in.btm.Controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import in.btm.Entity.Product;
import in.btm.Exceptions.ProductNotFoundException;
import in.btm.Service.ProductService;
import in.btm.dto.ResponseStructure;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

	private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

	@Autowired
	private ProductService service;

	@PostMapping("/add")
	public ResponseEntity<ResponseStructure<Product>> addProduct(@RequestBody Product product) {

		logger.info("Received request to add product: {}", product);

		Product savedProduct = service.addProduct(product);

		logger.info("Product added successfully with ID: {}", savedProduct.getProductId());

		ResponseStructure<Product> responseStructure = new ResponseStructure<>();
		responseStructure.setMessage("Product added successfully");
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setData(savedProduct);

		return new ResponseEntity<>(responseStructure, HttpStatus.CREATED);
	}

	@GetMapping("/{productId}")
	public ResponseEntity<ResponseStructure<Product>> getProduct(@PathVariable("productId") Integer productId)
			throws ProductNotFoundException {

		logger.info("Fetching product with ID: {}", productId);

		Product product = service.getProduct(productId);

		logger.info("Product fetched successfully with ID: {}", productId);

		ResponseStructure<Product> responseStructure = new ResponseStructure<>();
		responseStructure.setMessage("Product fetched successfully");
		responseStructure.setData(product);
		responseStructure.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}

	@GetMapping
	public ResponseEntity<ResponseStructure<List<Product>>> getProducts() {

		logger.info("Fetching all products");

		List<Product> list = service.getAllTheProduct();

		logger.info("Fetched {} products", list.size());

		ResponseStructure<List<Product>> responseStructure = new ResponseStructure<>();
		responseStructure.setMessage("Products fetched successfully");
		responseStructure.setData(list);
		responseStructure.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}

	@PutMapping("/{productId}")
	public ResponseEntity<ResponseStructure<Product>> updateProduct(@PathVariable("productId") Integer productId,
			@RequestBody Product product) throws ProductNotFoundException {

		logger.info("Updating product with ID: {}", productId);

		Product newProduct = service.updateProduct(productId, product);

		logger.info("Product updated successfully with ID: {}", productId);

		ResponseStructure<Product> responseStructure = new ResponseStructure<>();
		responseStructure.setMessage("Product updated successfully");
		responseStructure.setData(newProduct);
		responseStructure.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}

	@DeleteMapping("/{productId}")
	public ResponseEntity<ResponseStructure<String>> deleteProduct(@PathVariable("productId") Integer productId)
			throws ProductNotFoundException {

		logger.info("Deleting product with ID: {}", productId);

		service.deleteProduct(productId);

		logger.info("Product deleted successfully with ID: {}", productId);

		ResponseStructure<String> responseStructure = new ResponseStructure<>();
		responseStructure.setMessage("Product deleted successfully");
		responseStructure.setData("Product with ID " + productId + " has been deleted");
		responseStructure.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(responseStructure, HttpStatus.OK);
	}
}