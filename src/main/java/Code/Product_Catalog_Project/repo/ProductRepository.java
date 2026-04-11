package Code.Product_Catalog_Project.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Code.Product_Catalog_Project.model.product;

@Repository
public interface ProductRepository extends JpaRepository<product,Long>{
	
	List<product> findByCategoryId(long category_id);																						//custom method not inherited through JPA

}
