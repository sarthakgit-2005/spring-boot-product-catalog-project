package Code.Product_Catalog_Project.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Code.Product_Catalog_Project.model.category;

@Repository
public interface CategoryRepository extends JpaRepository<category,Long>{

}
