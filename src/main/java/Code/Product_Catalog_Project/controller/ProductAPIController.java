package Code.Product_Catalog_Project.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import Code.Product_Catalog_Project.model.product;
import Code.Product_Catalog_Project.repo.ProductRepository;
import Code.Product_Catalog_Project.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductAPIController {

		private final ProductRepository productRepository; 
		
		public ProductAPIController(ProductRepository productRepository) {
			super();
			this.productRepository = productRepository;
		}

		@Autowired
		private ProductService productService;
		
		@GetMapping("/category/{category_id}")
		public List<product> getProductByCatgeoryId(@PathVariable Long category_id)														//Select *
		{
			return productService.getAllProductsByCategoryId(category_id);
		}
		
		@GetMapping("/{id}")																											//get product data for a particular id
		public ResponseEntity<product> getSpecificproduct(@PathVariable Long id )
		{
			return productService.getProductById(id).map(ResponseEntity :: ok).orElseGet(()->ResponseEntity.notFound().build());
			
			//If found, return 200 OK with the category
			//If not found, return 404 Not Found
		}
		
		@PutMapping("/category/{categoryId}/{productId}")
		public ResponseEntity<product> UpdateProduct(@PathVariable long categoryId ,@PathVariable long productId, @RequestBody product newProduct)								//update
		{
			product product2= productService.updateProduct(categoryId,productId,newProduct);
			return new ResponseEntity<>(product2,HttpStatus.OK);
		}
		
		@DeleteMapping("/{id}")
		public ResponseEntity<?> DeleteProduct(@PathVariable long id)																	//delete
		{
			try {
				if(!productRepository.existsById(id))
				{
					return ResponseEntity.status(404).body("Product with ID " + id + " not found.");
				}
			
				productRepository.deleteById(id);
				return ResponseEntity.noContent().build();
			
			}
			catch (Exception e)
			{
				System.out.println("Error in deleting the product " + " " + e.getMessage());
				return ResponseEntity.status(500).body("Internal Server Error: " + e.getMessage());
			}
		
		}
		
		//Inserting Product according to category Id
																	
		@PostMapping("/category/{categoryId}")																							//insert
		public ResponseEntity<product> InsertProductforCategoryId(@PathVariable Long categoryId, @RequestBody product product)
		{
		product product1 = productService.insertProductByCategoryId(categoryId, product);
		return new ResponseEntity<>(product1,HttpStatus.CREATED);
		}
}
