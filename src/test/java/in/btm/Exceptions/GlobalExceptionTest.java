package in.btm.Exceptions;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.core.MethodParameter;

import in.btm.dto.ResponseStructure;

public class GlobalExceptionTest {

	private GlobalException globalException;

	@BeforeEach
	void setUp() {
		globalException = new GlobalException();
	}

	@Test
	void testHandleProductNotFoundException() {

		ProductNotFoundException ex = new ProductNotFoundException("Product not found with ID: 1");

		ResponseEntity<ResponseStructure<String>> response = globalException.handleProductNotFoundException(ex);

		assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
		assertEquals("Product not found with ID: 1", response.getBody().getMessage());
		assertEquals(404, response.getBody().getStatusCode());
		assertNull(response.getBody().getData());
	}

	@Test
	void testHandleReviewNotFoundException() {

		ReviewNotFoundException ex = new ReviewNotFoundException("Review not found with ID: 1");

		ResponseEntity<ResponseStructure<String>> response = globalException.handleReviewNotFoundException(ex);

		assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
		assertEquals("Review not found with ID: 1", response.getBody().getMessage());
		assertEquals(404, response.getBody().getStatusCode());
		assertNull(response.getBody().getData());
	}

	@Test
	void testHandleValidationExceptions() {

		BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "product");

		bindingResult.addError(new FieldError("product", "productName", "Product name is required"));

		MethodArgumentNotValidException exception = new MethodArgumentNotValidException((MethodParameter) null,
				bindingResult);

		ResponseEntity<ResponseStructure<Map<String, String>>> response = globalException
				.handleValidationExceptions(exception);

		assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

		assertEquals("Validation Failed", response.getBody().getMessage());

		assertEquals(400, response.getBody().getStatusCode());

		assertEquals("Product name is required", response.getBody().getData().get("productName"));
	}
}