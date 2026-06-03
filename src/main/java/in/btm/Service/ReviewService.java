package in.btm.Service;

import java.util.List;

import in.btm.Entity.Product;
import in.btm.Entity.Review;
import in.btm.Exceptions.ReviewNotFoundException;

public interface ReviewService {
	
	
	Review addReview(Review review) throws Exception;

	Review getReview(Integer reviewId) throws Exception;

	List<Review> getAllReviews();

	Review updateReview(Integer reviewId, Review review) throws Exception;

	void deleteReview(Integer reviewId) throws Exception;
	
	Product getProductByReviewId(Integer reviewId)throws ReviewNotFoundException ;

}
