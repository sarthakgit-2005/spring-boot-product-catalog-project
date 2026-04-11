package Code.Product_Catalog_Project.service;

import java.util.List;
import java.util.Optional;

import Code.Product_Catalog_Project.model.category;

public interface CategoryService {
	
	List<category>	getAllCategories();						//select operation
	category saveOrUpdateCategory(category category);			//insert/update
	void deletecategory(Long id); 								//delete
	Optional<category> getCategoryById(Long category_id);		//fetch category data by id 
	
}
