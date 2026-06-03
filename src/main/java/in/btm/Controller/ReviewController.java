package in.btm.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.btm.Entity.Product;
import in.btm.Entity.Review;
import in.btm.Exceptions.ReviewNotFoundException;
import in.btm.Service.ReviewService;
import in.btm.dto.ResponseStructure;
//import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/v1")
public class ReviewController {

	@Autowired
	private ReviewService reviewService;
	private static final Logger logger = LoggerFactory.getLogger(ReviewController.class);

	@PostMapping("/products/reviews")
	public ResponseEntity<ResponseStructure<Review>> addReview(@RequestBody Review review) throws Exception {

		logger.info("Received request to add review");

		Review savedReview = reviewService.addReview(review);

		logger.info("Review created successfully with ID: {}", savedReview.getReviewId());

		ResponseStructure<Review> structure = new ResponseStructure<>();
		structure.setMessage("Review Created Successfully");
		structure.setData(savedReview);
		structure.setStatusCode(HttpStatus.CREATED.value());

		return new ResponseEntity<>(structure, HttpStatus.CREATED);
	}

	@GetMapping("/products/reviews/{reviewId}")
	public ResponseEntity<ResponseStructure<Review>> getReview(@PathVariable("reviewId") Integer reviewId)
			throws Exception { // Specify the exception
		logger.info("Fetching review with ID: {}", reviewId);
		ResponseStructure<Review> structure = new ResponseStructure<>();
		Review existReview = reviewService.getReview(reviewId);
		logger.info("Review fetched successfully with ID: {}", reviewId);
		structure.setMessage("Review Fetched Successfully");
		structure.setData(existReview);
		structure.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	@GetMapping("/products/reviews")
	public ResponseEntity<ResponseStructure<List<Review>>> getAllReviews() {
		logger.info("Fetching all reviews");
		ResponseStructure<List<Review>> structure = new ResponseStructure<>();
		List<Review> list = reviewService.getAllReviews();
		logger.info("Fetched {} reviews", list.size());
		structure.setMessage("Reviews Fetched Successfully");
		structure.setData(list);
		structure.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	@PutMapping("/products/reviews/{reviewId}")
	public ResponseEntity<ResponseStructure<Review>> updateReview(@PathVariable("reviewId") Integer reviewId,
			@RequestBody Review review) throws Exception { // Specify the exception
		logger.info("Updating review with ID: {}", reviewId);

		ResponseStructure<Review> structure = new ResponseStructure<>();
		Review existReview = reviewService.updateReview(reviewId, review);
		logger.info("Review updated successfully with ID: {}", reviewId);
		structure.setMessage("Review updated Successfully");
		structure.setData(existReview);
		structure.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	@DeleteMapping("/products/reviews/{reviewId}")
	public ResponseEntity<ResponseStructure<String>> deleteReview(@PathVariable("reviewId") Integer reviewId)
			throws Exception { // Specify the exception
		ResponseStructure<String> structure = new ResponseStructure<>();
		logger.info("Deleting review with ID: {}", reviewId);
		// Call the service to delete the review
		reviewService.deleteReview(reviewId);
		logger.info("Review deleted successfully with ID: {}", reviewId);
		// Set the response details
		structure.setMessage("Review deleted successfully");
		structure.setData("Review with ID " + reviewId + " has been deleted.");
		structure.setStatusCode(HttpStatus.OK.value());

		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	@GetMapping("/reviews/{reviewId}/product")
	public ResponseEntity<ResponseStructure<Product>> getProductByReviewId(@PathVariable("reviewId") Integer reviewId)
			throws ReviewNotFoundException {
		logger.info("Fetching product for review ID: {}", reviewId);
		ResponseStructure<Product> structure = new ResponseStructure<>();
		Product product = reviewService.getProductByReviewId(reviewId);
		structure.setMessage("Product fetched successfully"); // Updated message
		structure.setData(product);
		structure.setStatusCode(HttpStatus.OK.value());

		logger.info("Product fetched successfully for review ID: {}", reviewId);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}
}
