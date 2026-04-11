package Code.Product_Catalog_Project.service;

import java.util.List;
import java.util.Optional;
import Code.Product_Catalog_Project.model.product;

public interface ProductService {

		List<product> getAllProductsByCategoryId(Long id);								//select * from product where category_id =	
		void deleteProduct(Long id);													//delete 
		Optional<product> getProductById(Long id);										//fetch product data by id 
		
		//insert product according to categoryId
		
		product insertProductByCategoryId(Long categoryId , product newproduct);

		//UPDATE
		product updateProduct(Long categoryId,Long productId, product updatedProduct);
}
