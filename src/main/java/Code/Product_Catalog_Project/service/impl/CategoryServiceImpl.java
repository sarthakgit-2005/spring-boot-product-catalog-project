package Code.Product_Catalog_Project.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Code.Product_Catalog_Project.model.category;
import Code.Product_Catalog_Project.repo.CategoryRepository;
import Code.Product_Catalog_Project.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{
			
	private CategoryRepository categoryRepository;															//@Autowired - FieldInjection

	public CategoryServiceImpl(CategoryRepository categoryRepository)												//constructor Injection  
	{
		this.categoryRepository = categoryRepository;
	}
	
	@Override
	public List<category> getAllCategories() {
		
		return categoryRepository.findAll() ;			//Inherited method from JPA (Query : Select * from category)
	}
	
	@Override
	public Optional<category> getCategoryById(Long category_id) {				
		
	
		return categoryRepository.findById(category_id);				// findById : inherited method of JPA
	}
	
	@Override
	@Transactional			//Ensures Atomicity for write operations 
	//insert when id is null and update when id!=null 
	
	public category saveOrUpdateCategory(category category) {
		
		return categoryRepository.save(category);				//save : inherited method of JPA (UPSERT : update / insert) 
	}

	/*
	@Override
	public void deletecategory(Long id) {
		
	categoryRepository.deleteById(id);
			
	// If the category has products assigned to it then that category cant be deleted 
	
	}
	*/
	@Override
	public void deletecategory(Long id) {

	    category category = categoryRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Category not found"));

	    // check if products are assigned
	    if (category.getProducts() != null && !category.getProducts().isEmpty()) {
	        throw new RuntimeException("Category cannot be deleted because products are assigned to it");
	    }

	    categoryRepository.delete(category);
	}

}
