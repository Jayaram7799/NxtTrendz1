package in.btm.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.btm.Entity.Product;

public interface ProductJparepositroy extends JpaRepository<Product, Integer> {

}
