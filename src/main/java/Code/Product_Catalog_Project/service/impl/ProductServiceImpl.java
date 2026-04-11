package Code.Product_Catalog_Project.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Code.Product_Catalog_Project.model.category;
import Code.Product_Catalog_Project.model.product;
import Code.Product_Catalog_Project.repo.CategoryRepository;
import Code.Product_Catalog_Project.repo.ProductRepository;
import Code.Product_Catalog_Project.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{

	private final CategoryRepository categoryRepository;
	private final ProductRepository productRepository;
	
	public ProductServiceImpl(CategoryRepository categoryRepository, ProductRepository productRepository) {
		this.categoryRepository = categoryRepository;
		this.productRepository = productRepository;
	}
	
	@Override
	public List<product> getAllProductsByCategoryId(Long id) {
		 
		return productRepository.findByCategoryId(id);
	}
	
	
	
	@Override
	public void deleteProduct(Long id) {
		
	productRepository.deleteById(id);
	}

	@Override
	public Optional<product> getProductById(Long id) {
		
		
		return productRepository.findById(id);
	}

	@Override
	public product insertProductByCategoryId(Long categoryId, product newproduct) {

		Optional<category> category1=categoryRepository.findById(categoryId);
		if(category1.isEmpty())
		{
			throw new RuntimeException("Category with Id " + " " + categoryId + " " + "Not Found");			//RuntimeException : UnChecked Exception
		}
		category actualcategory =category1.get();
		newproduct.setCategory(actualcategory);
		
		return productRepository.save(newproduct);
	}

	@Override
	public product updateProduct(Long categoryId,Long productId, product updatedProduct) {
		
		product ExistingProduct=productRepository.findById(productId).orElseThrow(()->new  RuntimeException("Product with Id" + " " + productId + " " + "Not Found"));
		if(ExistingProduct.getCategory()==null || !ExistingProduct.getCategory().getId().equals(categoryId))
		{
				throw new RuntimeException("Product with Id" + " " + productId + "Does not Belong to catgory with id" + " " + categoryId);
		}
		
		
		updatedProduct.setId(productId);
		updatedProduct.setCategory(ExistingProduct.getCategory());
		
		return productRepository.save(updatedProduct);
	}
}
