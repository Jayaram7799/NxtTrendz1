package in.btm.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.btm.Entity.Review;

public interface ReviewJpaReposioty extends JpaRepository<Review, Integer>{

}
