package in.btm.Service;

import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.btm.Entity.Product;
import in.btm.Entity.Review;
import in.btm.Exceptions.ProductNotFoundException;
import in.btm.Exceptions.ReviewNotFoundException;
import in.btm.Repository.ProductJparepositroy;
import in.btm.Repository.ReviewJpaReposioty;

@Service
public class ReviewServiceImpl implements ReviewService {

	@Autowired
	private ReviewJpaReposioty reviewRepository;

	@Autowired
	private ProductJparepositroy productRepository;

	private static final Logger logger = LoggerFactory.getLogger(ReviewServiceImpl.class);

	@Override
	public Review addReview(Review review) throws ProductNotFoundException {

		Integer productId = review.getProduct().getProductId();

		logger.info("Adding review for product ID: {}", productId);

		Optional<Product> productOpt = productRepository.findById(productId);

		if (productOpt.isPresent()) {

			Product product = productOpt.get();

			review.setProduct(product);

			Review savedReview = reviewRepository.save(review);

			logger.info("Review added successfully with ID: {}", savedReview.getReviewId());

			return savedReview;
		}

		logger.error("Product not found while adding review. Product ID: {}", productId);

		throw new ProductNotFoundException("Product not found with ID: " + productId);
	}

	@Override
	public Review getReview(Integer reviewId) throws ReviewNotFoundException {

		logger.info("Fetching review with ID: {}", reviewId);

		Optional<Review> reviewOpt = reviewRepository.findById(reviewId);

		if (reviewOpt.isPresent()) {

			logger.info("Review found with ID: {}", reviewId);

			return reviewOpt.get();
		}

		logger.error("Review not found with ID: {}", reviewId);

		throw new ReviewNotFoundException("Review not found with id: " + reviewId);
	}

	@Override
	public List<Review> getAllReviews() {

		logger.info("Fetching all reviews");

		List<Review> reviews = reviewRepository.findAll();

		logger.info("Total reviews found: {}", reviews.size());

		return reviews;
	}

	@Override
	public Review updateReview(Integer reviewId, Review review)
			throws ReviewNotFoundException, ProductNotFoundException {

		logger.info("Updating review with ID: {}", reviewId);

		Optional<Review> existingReviewOpt = reviewRepository.findById(reviewId);

		if (existingReviewOpt.isPresent()) {

			Review existingReview = existingReviewOpt.get();

			logger.debug("Existing review found: {}", existingReview);

			// Update Product
			if (review.getProduct() != null) {

				Integer productId = review.getProduct().getProductId();

				logger.info("Validating product with ID: {}", productId);

				Optional<Product> productOpt = productRepository.findById(productId);

				if (productOpt.isPresent()) {

					Product product = productOpt.get();

					existingReview.setProduct(product);

					logger.info("Product association updated successfully. Product ID: {}", productId);

				} else {

					logger.error("Product not found while updating review. Product ID: {}", productId);

					throw new ProductNotFoundException("Product not found with ID: " + productId);
				}
			}

			// Update Review Content
			if (review.getReviewContent() != null) {

				logger.debug("Updating review content for Review ID: {}", reviewId);

				existingReview.setReviewContent(review.getReviewContent());
			}

			// Update Rating
			if (review.getRating() != null) {

				logger.debug("Updating rating for Review ID: {} to {}", reviewId, review.getRating());

				existingReview.setRating(review.getRating());
			}

			Review updatedReview = reviewRepository.save(existingReview);

			logger.info("Review updated successfully with ID: {}", reviewId);

			return updatedReview;
		}

		logger.error("Review not found while updating. Review ID: {}", reviewId);

		throw new ReviewNotFoundException("Review not found with Id: " + reviewId);
	}

	@Override
	public void deleteReview(Integer reviewId) throws ReviewNotFoundException {

		logger.info("Deleting review with ID: {}", reviewId);

		Review review = reviewRepository.findById(reviewId).orElseThrow(() -> {
			logger.error("Review not found with ID: {}", reviewId);
			return new ReviewNotFoundException("Review not found with id: " + reviewId);
		});

		reviewRepository.delete(review);

		logger.info("Review deleted successfully with ID: {}", reviewId);
	}

	@Override
	public Product getProductByReviewId(Integer reviewId) throws ReviewNotFoundException {

		logger.info("Fetching product by review ID: {}", reviewId);

		Optional<Review> review = reviewRepository.findById(reviewId);

		if (review.isPresent()) {

			Product product = review.get().getProduct();

			logger.info("Product found for review ID: {}", reviewId);

			return product;
		}

		logger.error("Review not found with ID: {}", reviewId);

		throw new ReviewNotFoundException("Review not found with Id: " + reviewId);
	}

}
