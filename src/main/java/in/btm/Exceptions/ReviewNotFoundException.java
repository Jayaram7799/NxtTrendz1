package in.btm.Exceptions;

public class ReviewNotFoundException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String message;

	 public ReviewNotFoundException(String message) {
	        super(message); // This ensures the message is passed to the exception
	    }
}
