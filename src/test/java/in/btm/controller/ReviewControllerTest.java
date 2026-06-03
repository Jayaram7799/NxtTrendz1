package in.btm.controller;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import in.btm.Controller.ReviewController;
import in.btm.Entity.Product;
import in.btm.Entity.Review;
import in.btm.Service.ReviewService;

@WebMvcTest(ReviewController.class)
class ReviewControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private ReviewService reviewService;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void testAddReview() throws Exception {

		Product product = new Product();
		product.setProductId(3);

		Review review = new Review();
		review.setReviewId(1);
		review.setReviewContent("Great Product");
		review.setRating(5);
		review.setProduct(product);

		when(reviewService.addReview(any(Review.class))).thenReturn(review);

		mockMvc.perform(post("/api/v1/products/reviews").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(review))).andExpect(status().isCreated())
				.andExpect(jsonPath("$.message").value("Review Created Successfully"))
				.andExpect(jsonPath("$.statusCode").value(201)).andExpect(jsonPath("$.data.reviewId").value(1));
	}

	@Test
	void testGetReview() throws Exception {

		Product product = new Product();
		product.setProductId(3);

		Review review = new Review();
		review.setReviewId(1);
		review.setReviewContent("Great Product");
		review.setRating(5);
		review.setProduct(product);

		when(reviewService.getReview(1)).thenReturn(review);

		mockMvc.perform(get("/api/v1/products/reviews/1")).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Review Fetched Successfully"))
				.andExpect(jsonPath("$.data.reviewId").value(1));
	}

	@Test
	void testGetAllReviews() throws Exception {

		Product product = new Product();
		product.setProductId(3);

		Review review = new Review();
		review.setReviewId(1);
		review.setReviewContent("Great Product");
		review.setRating(5);
		review.setProduct(product);

		when(reviewService.getAllReviews()).thenReturn(Arrays.asList(review));

		mockMvc.perform(get("/api/v1/products/reviews")).andExpect(status().isOk())
				.andExpect(jsonPath("$.data.length()").value(1));
	}

	@Test
	void testUpdateReview() throws Exception {

		Product product = new Product();
		product.setProductId(3);

		Review review = new Review();
		review.setReviewId(1);
		review.setReviewContent("Updated Review");
		review.setRating(4);
		review.setProduct(product);

		when(reviewService.updateReview(any(Integer.class), any(Review.class))).thenReturn(review);

		mockMvc.perform(put("/api/v1/products/reviews/1").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(review))).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Review updated Successfully"));
	}

	@Test
	void testDeleteReview() throws Exception {

		mockMvc.perform(delete("/api/v1/products/reviews/1")).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Review deleted successfully"));
	}

	@Test
	void testGetProductByReviewId() throws Exception {

		Product product = new Product();
		product.setProductId(3);
		product.setProductName("Laptop");

		when(reviewService.getProductByReviewId(1)).thenReturn(product);

		mockMvc.perform(get("/api/v1/reviews/1/product")).andExpect(status().isOk())
				.andExpect(jsonPath("$.message").value("Product fetched successfully"))
				.andExpect(jsonPath("$.data.productId").value(3));
	}
}