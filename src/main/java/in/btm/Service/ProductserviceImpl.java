package in.btm.Service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.btm.Entity.Product;
import in.btm.Exceptions.ProductNotFoundException;
import in.btm.Repository.ProductJparepositroy;

@Service
public class ProductserviceImpl implements ProductService {

	private static final Logger logger = LoggerFactory.getLogger(ProductserviceImpl.class);

	@Autowired
	private ProductJparepositroy repo;

	@Override
	public Product addProduct(Product p) {

		logger.info("Adding product: {}", p.getProductName());

		Product savedProduct = repo.save(p);

		logger.info("Product saved successfully with ID: {}", savedProduct.getProductId());

		return savedProduct;
	}

	@Override
	public List<Product> getAllTheProduct() {

		logger.info("Fetching all products");

		List<Product> products = repo.findAll();

		logger.info("Total products found: {}", products.size());

		return products;
	}

	@Override
	public Product getProduct(Integer productId) throws ProductNotFoundException {

		logger.info("Fetching product with ID: {}", productId);

		Optional<Product> product = repo.findById(productId);

		if (product.isPresent()) {
			logger.info("Product found with ID: {}", productId);
			return product.get();
		}

		logger.error("Product not found with ID: {}", productId);

		throw new ProductNotFoundException("Product Not Found with Id : " + productId);
	}

	@Override
	public Product updateProduct(Integer productId, Product product) throws ProductNotFoundException {

		logger.info("Updating product with ID: {}", productId);

		Optional<Product> existProduct = repo.findById(productId);

		if (existProduct.isPresent()) {

			Product updatedProduct = existProduct.get();

			if (product.getProductName() != null) {
				updatedProduct.setProductName(product.getProductName());
			}

			if (product.getPrice() != null) {
				updatedProduct.setPrice(product.getPrice());
			}

			Product savedProduct = repo.save(updatedProduct);

			logger.info("Product updated successfully with ID: {}", productId);

			return savedProduct;
		}

		logger.error("Product not found for update. ID: {}", productId);

		throw new ProductNotFoundException("Product Not Found with Id : " + productId);
	}

	@Override
	public void deleteProduct(Integer productId) throws ProductNotFoundException {

		logger.info("Deleting product with ID: {}", productId);

		Optional<Product> existProduct = repo.findById(productId);

		if (existProduct.isPresent()) {
			repo.deleteById(productId);

			logger.info("Product deleted successfully with ID: {}", productId);
			return;
		}

		logger.error("Product not found for deletion. ID: {}", productId);

		throw new ProductNotFoundException("Product Not Found with Id : " + productId);
	}
}