package in.btm.Service;

import java.util.List;

import in.btm.Entity.Product;
import in.btm.Exceptions.ProductNotFoundException;

public interface ProductService {

	Product addProduct(Product p);

	List<Product> getAllTheProduct();

	Product getProduct(Integer productId)throws ProductNotFoundException; 

	Product updateProduct(Integer productId, Product product)throws ProductNotFoundException;
	
	void deleteProduct(Integer productId)  throws ProductNotFoundException ;

}
