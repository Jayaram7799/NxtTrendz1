package in.btm.controller;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;

import in.btm.Controller.ProductController;
import in.btm.Entity.Product;
import in.btm.Service.ProductService;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private ProductService productService;

	@InjectMocks
	private ProductController productController;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);
		this.mockMvc = MockMvcBuilders.standaloneSetup(productController).build();
	}

	@Test
	public void testAddProduct() throws Exception {
		Product product = new Product();
		product.setProductId(1);
		product.setProductName("Lenovo Ideapad slim 3 11th Generation");
		product.setPrice(59999.50);

		when(productService.addProduct(product)).thenReturn(product);

		// Convert Product to JSON
		ObjectMapper objectMapper = new ObjectMapper();
		String productJson = objectMapper.writeValueAsString(product);

		mockMvc.perform(post("/api/v1/products/add").contentType(MediaType.APPLICATION_JSON).content(productJson))
				.andExpect(status().isCreated()) // Expecting 201 Created for a successful POST
				.andExpect(jsonPath("$.data.productId").value(1))
				.andExpect(jsonPath("$.data.productName").value("Lenovo Ideapad slim 3 11th Generation"))
				.andExpect(jsonPath("$.data.price").value(59999.50));
	}

	@Test
	public void testGetProduct() throws Exception {
		Product product = new Product();
		product.setProductId(1);
		product.setProductName("Lenovo Ideapad slim 3 11th Generation");
		product.setPrice(59999.50);

		when(productService.getProduct(1)).thenReturn(product);

		mockMvc.perform(get("/api/v1/products/1").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(jsonPath("$.data.productId").value(1))
				.andExpect(jsonPath("$.data.productName").value("Lenovo Ideapad slim 3 11th Generation"))
				.andExpect(jsonPath("$.data.price").value(59999.50));
	}

	@Test
	public void testGetAllProducts() throws Exception {
		// Create some sample products
		Product product1 = new Product();
		product1.setProductId(1);
		product1.setProductName("Lenovo Ideapad slim 3 11th Generation");
		product1.setPrice(59999.50);

		Product product2 = new Product();
		product2.setProductId(2);
		product2.setProductName("Dell Inspiron");
		product2.setPrice(49999.50);

		// Create a list of products
		List<Product> productList = Arrays.asList(product1, product2);

		// Mock the service to return the list of products
		when(productService.getAllTheProduct()).thenReturn(productList);

		// Perform the GET request and check the response
		mockMvc.perform(get("/api/v1/products").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(jsonPath("$.data[0].productId").value(1))
				.andExpect(jsonPath("$.data[0].productName").value("Lenovo Ideapad slim 3 11th Generation"))
				.andExpect(jsonPath("$.data[0].price").value(59999.50))
				.andExpect(jsonPath("$.data[1].productId").value(2))
				.andExpect(jsonPath("$.data[1].productName").value("Dell Inspiron"))
				.andExpect(jsonPath("$.data[1].price").value(49999.50));

	}

	@Test
	public void testUpdateProduct() throws Exception {
		// Create a sample existing product
		Product existingProduct = new Product();
		existingProduct.setProductId(1);
		existingProduct.setProductName("Old Product Name");
		existingProduct.setPrice(45000.00);

		// Create a sample updated product
		Product updatedProduct = new Product();
		updatedProduct.setProductId(1);
		updatedProduct.setProductName("Updated Product Name");
		updatedProduct.setPrice(59999.50);

		// Mock the service to return the updated product
		when(productService.updateProduct(1, updatedProduct)).thenReturn(updatedProduct);

		// Convert updatedProduct to JSON using ObjectMapper
		ObjectMapper objectMapper = new ObjectMapper();
		String updatedProductJson = objectMapper.writeValueAsString(updatedProduct);

		// Perform the PUT request and check the response
		mockMvc.perform(put("/api/v1/products/1").contentType(MediaType.APPLICATION_JSON).content(updatedProductJson)) // Send
																														// the
																														// JSON
																														// request
																														// body
				.andExpect(status().isOk()) // Expect HTTP 200 OK
				.andExpect(jsonPath("$.data.productId").value(1))
				.andExpect(jsonPath("$.data.productName").value("Updated Product Name"))
				.andExpect(jsonPath("$.data.price").value(59999.50));
	}

	@Test
	public void deleteProduct() throws Exception {
		// Create a sample existing product (if needed for the test setup)
		Product existingProduct = new Product();
		existingProduct.setProductId(1);
		existingProduct.setProductName("Old Product Name");
		existingProduct.setPrice(45000.00);

		// Mock the service to do nothing when delete is called
		doNothing().when(productService).deleteProduct(1);

		// Perform the DELETE request and check the status
		mockMvc.perform(delete("/api/v1/products/1").contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk()); // Expect HTTP 200 OK
	}
}
