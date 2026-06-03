package in.btm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import in.btm.Entity.Product;
import in.btm.Entity.Review;
import in.btm.Exceptions.ProductNotFoundException;
import in.btm.Exceptions.ReviewNotFoundException;
import in.btm.Repository.ProductJparepositroy;
import in.btm.Repository.ReviewJpaReposioty;
import in.btm.Service.ReviewServiceImpl;

@ExtendWith(MockitoExtension.class)
class ReviewServiceImplTest {

	@Mock
	private ReviewJpaReposioty reviewRepository;

	@Mock
	private ProductJparepositroy productRepository;

	@InjectMocks
	private ReviewServiceImpl service;

	private Product product;
	private Review review;

	@BeforeEach
	void setUp() {

		product = new Product();
		product.setProductId(1);
		product.setProductName("Laptop");

		review = new Review();
		review.setReviewId(1);
		review.setReviewContent("Excellent Product");
		review.setRating(5);
		review.setProduct(product);
	}

	@Test
	void testAddReviewSuccess() throws ProductNotFoundException {

		when(productRepository.findById(1)).thenReturn(Optional.of(product));

		when(reviewRepository.save(any(Review.class))).thenReturn(review);

		Review result = service.addReview(review);

		assertNotNull(result);
		assertEquals(1, result.getReviewId());

		verify(productRepository).findById(1);
		verify(reviewRepository).save(any(Review.class));
	}

	@Test
	void testAddReviewProductNotFound() {

		when(productRepository.findById(1)).thenReturn(Optional.empty());

		assertThrows(ProductNotFoundException.class, () -> service.addReview(review));

		verify(productRepository).findById(1);
	}

	@Test
	void testGetReviewSuccess() throws ReviewNotFoundException {

		when(reviewRepository.findById(1)).thenReturn(Optional.of(review));

		Review result = service.getReview(1);

		assertEquals(1, result.getReviewId());

		verify(reviewRepository).findById(1);
	}

	@Test
	void testGetReviewNotFound() {

		when(reviewRepository.findById(1)).thenReturn(Optional.empty());

		assertThrows(ReviewNotFoundException.class, () -> service.getReview(1));
	}

	@Test
	void testGetAllReviews() {

		when(reviewRepository.findAll()).thenReturn(Arrays.asList(review));

		List<Review> reviews = service.getAllReviews();

		assertEquals(1, reviews.size());

		verify(reviewRepository).findAll();
	}

	@Test
	void testUpdateReviewSuccess() throws ReviewNotFoundException, ProductNotFoundException {

		Review updateRequest = new Review();
		updateRequest.setReviewContent("Updated Review");
		updateRequest.setRating(4);
		updateRequest.setProduct(product);

		when(reviewRepository.findById(1)).thenReturn(Optional.of(review));

		when(productRepository.findById(1)).thenReturn(Optional.of(product));

		when(reviewRepository.save(any(Review.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Review result = service.updateReview(1, updateRequest);

		assertEquals("Updated Review", result.getReviewContent());

		assertEquals(4, result.getRating());

		verify(reviewRepository).findById(1);
		verify(productRepository).findById(1);
		verify(reviewRepository).save(any(Review.class));
	}

	@Test
	void testUpdateReviewProductNotFound() {

		Product invalidProduct = new Product();
		invalidProduct.setProductId(99);

		Review updateRequest = new Review();
		updateRequest.setProduct(invalidProduct);

		when(reviewRepository.findById(1)).thenReturn(Optional.of(review));

		when(productRepository.findById(99)).thenReturn(Optional.empty());

		ProductNotFoundException ex = assertThrows(ProductNotFoundException.class,
				() -> service.updateReview(1, updateRequest));

		assertEquals("Product not found with ID: 99", ex.getMessage());

		verify(reviewRepository).findById(1);
		verify(productRepository).findById(99);
	}

	@Test
	void testUpdateReviewWithoutProduct() throws ReviewNotFoundException, ProductNotFoundException {

		Review updateRequest = new Review();
		updateRequest.setReviewContent("Updated Review");
		updateRequest.setRating(4);

		when(reviewRepository.findById(1)).thenReturn(Optional.of(review));

		when(reviewRepository.save(any(Review.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Review result = service.updateReview(1, updateRequest);

		assertEquals("Updated Review", result.getReviewContent());

		assertEquals(4, result.getRating());

		verify(reviewRepository).save(any(Review.class));

		verify(productRepository, never()).findById(anyInt());
	}

	@Test
	void testUpdateReviewWithNullFields() throws ReviewNotFoundException, ProductNotFoundException {

		Review updateRequest = new Review();

		when(reviewRepository.findById(1)).thenReturn(Optional.of(review));

		when(reviewRepository.save(any(Review.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Review result = service.updateReview(1, updateRequest);

		assertNotNull(result);

		verify(reviewRepository).save(any(Review.class));
	}

	@Test
	void testUpdateReviewReviewNotFound() {

		when(reviewRepository.findById(1)).thenReturn(Optional.empty());

		assertThrows(ReviewNotFoundException.class, () -> service.updateReview(1, review));
	}

	@Test
	void testDeleteReviewSuccess() throws ReviewNotFoundException {

		when(reviewRepository.findById(1)).thenReturn(Optional.of(review));

		service.deleteReview(1);

		verify(reviewRepository).delete(review);
	}

	@Test
	void testDeleteReviewNotFound() {

		when(reviewRepository.findById(1)).thenReturn(Optional.empty());

		assertThrows(ReviewNotFoundException.class, () -> service.deleteReview(1));
	}

	@Test
	void testGetProductByReviewIdSuccess() throws ReviewNotFoundException {

		when(reviewRepository.findById(1)).thenReturn(Optional.of(review));

		Product result = service.getProductByReviewId(1);

		assertEquals(1, result.getProductId());

		verify(reviewRepository).findById(1);
	}

	@Test
	void testGetProductByReviewIdNotFound() {

		when(reviewRepository.findById(1)).thenReturn(Optional.empty());

		assertThrows(ReviewNotFoundException.class, () -> service.getProductByReviewId(1));
	}
}