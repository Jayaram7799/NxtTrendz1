package in.btm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import in.btm.Entity.Product;
import in.btm.Exceptions.ProductNotFoundException;
import in.btm.Repository.ProductJparepositroy;
import in.btm.Service.ProductserviceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductserviceImplTest {

	@Mock
	private ProductJparepositroy repo;

	@InjectMocks
	private ProductserviceImpl service;

	private Product product;

	@BeforeEach
	void setUp() {
		product = new Product();
		product.setProductId(1);
		product.setProductName("Laptop");
		product.setPrice(50000.0);
	}

	@Test
	void testAddProduct() {

		when(repo.save(product)).thenReturn(product);

		Product savedProduct = service.addProduct(product);

		assertNotNull(savedProduct);
		assertEquals("Laptop", savedProduct.getProductName());

		verify(repo, times(1)).save(product);
	}

	@Test
	void testGetAllProducts() {

		List<Product> products = Arrays.asList(product);

		when(repo.findAll()).thenReturn(products);

		List<Product> result = service.getAllTheProduct();

		assertEquals(1, result.size());

		verify(repo, times(1)).findAll();
	}

	@Test
	void testGetProduct_Success() throws ProductNotFoundException {

		when(repo.findById(1)).thenReturn(Optional.of(product));

		Product result = service.getProduct(1);

		assertNotNull(result);
		assertEquals(1, result.getProductId());

		verify(repo, times(1)).findById(1);
	}

	@Test
	void testGetProduct_NotFound() {

		when(repo.findById(1)).thenReturn(Optional.empty());

		assertThrows(ProductNotFoundException.class, () -> {
			service.getProduct(1);
		});

		verify(repo, times(1)).findById(1);
	}

	@Test
	void testUpdateProduct_Success() throws ProductNotFoundException {

		Product updateRequest = new Product();
		updateRequest.setProductName("Gaming Laptop");
		updateRequest.setPrice(70000.0);

		when(repo.findById(1)).thenReturn(Optional.of(product));
		when(repo.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Product updatedProduct = service.updateProduct(1, updateRequest);

		assertEquals("Gaming Laptop", updatedProduct.getProductName());
		assertEquals(70000.0, updatedProduct.getPrice());

		verify(repo, times(1)).findById(1);
		verify(repo, times(1)).save(any(Product.class));
	}

	@Test
	void testUpdateProduct_NotFound() {

		when(repo.findById(1)).thenReturn(Optional.empty());

		assertThrows(ProductNotFoundException.class, () -> {
			service.updateProduct(1, product);
		});

		verify(repo, times(1)).findById(1);
	}

	@Test
	void testDeleteProduct_Success() throws ProductNotFoundException {

		when(repo.findById(1)).thenReturn(Optional.of(product));

		service.deleteProduct(1);

		verify(repo, times(1)).findById(1);
		verify(repo, times(1)).deleteById(1);
	}

	@Test
	void testDeleteProduct_NotFound() {

		when(repo.findById(1)).thenReturn(Optional.empty());

		assertThrows(ProductNotFoundException.class, () -> {
			service.deleteProduct(1);
		});

		verify(repo, times(1)).findById(1);
		verify(repo, never()).deleteById(anyInt());
	}

	@Test
	void testUpdateProduct_WithNullProductName() throws ProductNotFoundException {

		Product existingProduct = new Product();
		existingProduct.setProductId(1);
		existingProduct.setProductName("Laptop");
		existingProduct.setPrice(50000.0);

		Product updateRequest = new Product();
		updateRequest.setPrice(70000.0);

		when(repo.findById(1)).thenReturn(Optional.of(existingProduct));

		when(repo.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Product result = service.updateProduct(1, updateRequest);

		assertEquals("Laptop", result.getProductName());

		assertEquals(70000.0, result.getPrice());

		verify(repo).save(any(Product.class));
	}

	@Test
	void testUpdateProduct_WithNullPrice() throws ProductNotFoundException {

		Product existingProduct = new Product();
		existingProduct.setProductId(1);
		existingProduct.setProductName("Laptop");
		existingProduct.setPrice(50000.0);

		Product updateRequest = new Product();
		updateRequest.setProductName("Gaming Laptop");

		when(repo.findById(1)).thenReturn(Optional.of(existingProduct));

		when(repo.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Product result = service.updateProduct(1, updateRequest);

		assertEquals("Gaming Laptop", result.getProductName());

		assertEquals(50000.0, result.getPrice());

		verify(repo).save(any(Product.class));
	}

	@Test
	void testUpdateProduct_WithNullFields() throws ProductNotFoundException {

		Product existingProduct = new Product();
		existingProduct.setProductId(1);
		existingProduct.setProductName("Laptop");
		existingProduct.setPrice(50000.0);

		Product updateRequest = new Product();

		when(repo.findById(1)).thenReturn(Optional.of(existingProduct));

		when(repo.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Product result = service.updateProduct(1, updateRequest);

		assertEquals("Laptop", result.getProductName());

		assertEquals(50000.0, result.getPrice());

		verify(repo).save(any(Product.class));
	}
}