package Code.Product_Catalog_Project.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Code.Product_Catalog_Project.model.category;
import Code.Product_Catalog_Project.repo.CategoryRepository;
import Code.Product_Catalog_Project.service.CategoryService;

@RestController																													//returns data in the form of XML/JSON
@RequestMapping("/api/category")				//@RestController is combination of @Controller + @RequestBody(used for conversion of JSON to JAVA )
//Maps HTTP Request to Controller 
public class CategoryAPIController 
{
    private final CategoryRepository categoryRepository;
	private final CategoryService categoryService;
	
	public CategoryAPIController(CategoryRepository categoryRepository, CategoryService categoryService) {
		this.categoryRepository = categoryRepository;
		this.categoryService = categoryService;
	}

	@GetMapping
	public List<category> GetAllCategories()																					// get category data i.e SELECT *
	{
		return categoryService.getAllCategories();
	}
	 
	
	@GetMapping("/{id}")																											//get category data for a particular id
	public ResponseEntity<category> getSpecificcategory(@PathVariable Long id )
	{
		return categoryService.getCategoryById(id).map(ResponseEntity :: ok).orElseGet(()->ResponseEntity.notFound().build());
		
		//If found, return 200 OK with the category
		//If not found, return 404 Not Found
	}
	
	@PostMapping																	
	public ResponseEntity<category> Insert(@RequestBody category category)															//used for INSERT operation
	{
		category category1=categoryService.saveOrUpdateCategory(category);
		return new ResponseEntity<>(category1 , HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")																
	public ResponseEntity<category> updateCategory(@PathVariable Long id,@RequestBody category categoryDetails)					//used for UPDATE operation
	{
		categoryDetails.setId(id);
		category updateCategory=categoryService.saveOrUpdateCategory(categoryDetails);
		return new ResponseEntity<>(updateCategory , HttpStatus.OK);
	}
	
	/*
	@DeleteMapping("/{id}")																			
	public ResponseEntity<Void> DeleteCategory(@PathVariable Long id)
	{
		Optional<category> categoryOptional= categoryRepository.findById(id);
		
		if(categoryOptional.isEmpty())
		{
				return ResponseEntity.notFound().build();
		}
		category actualRecord= categoryOptional.get();																				//retrieve actual category entity from optional object
	
		try {
			categoryRepository.delete(actualRecord);
			return ResponseEntity.noContent().build();
		}
		catch(Exception e){
			
			 System.out.println("Error deleting category ID " + id + ": " + e.getMessage() + "Some Products Might Be Associated with it");
			 return ResponseEntity.status(500).build();
		}
	}
	*/
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCategory(@PathVariable Long id) {

	    try {
	        categoryService.deletecategory(id);
	        return ResponseEntity.noContent().build(); // 204
	    } 
	    catch (RuntimeException e) {
	        return ResponseEntity.badRequest().body(e.getMessage()); // 400
	    }
	}
}