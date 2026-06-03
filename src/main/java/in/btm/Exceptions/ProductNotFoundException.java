package in.btm.Exceptions;

public class ProductNotFoundException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
String message="";

	public ProductNotFoundException(String message) {
		super(message);
		this.message=message;
	}

	
	

}
