package com.example.product_service.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.product_service.entity.CSVHelper;
import com.example.product_service.entity.ProductEntity;
import com.example.product_service.exception.DuplicateProduct;
import com.example.product_service.exception.OutOfStockException;
import com.example.product_service.exception.QuantityExceededException;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	com.example.product_service.repo.ProductRepo ProductRepo;

	@Autowired
	CSVHelper CSVHelper;
	
	@Override
	public ProductEntity save(ProductEntity productEntity) {
		if (ProductRepo.existsByName(productEntity.getName())) {
			throw new DuplicateProduct(productEntity.getName());
		}
		if (productEntity.getQuantity() == null || productEntity.getQuantity() <= 0) {

			throw new QuantityExceededException("Quantity must be greater than 0.");
		}
		return ProductRepo.save(productEntity);
	}

	@Override
	public ProductEntity getProduct(Long id) {

		return ProductRepo.findById(id).orElseThrow(() -> new OutOfStockException(id));

	}

	@Override
	public List<ProductEntity> saveAll(List<ProductEntity> productEntity) {

		if (((ProductEntity) productEntity).getQuantity() == null
				|| ((ProductEntity) productEntity).getQuantity() <= 0) {

			throw new QuantityExceededException("Quantity must be greater than 0.");
		}
		return ProductRepo.saveAll(productEntity);
	}

	@Override
	public List<ProductEntity> getAllProducts() {
		return ProductRepo.findAll();
	}

	@Override
	public ProductEntity update(Long id, ProductEntity productEntity) {
		return ProductRepo.findById(id).map(product -> {
			product.setName(productEntity.getName());
			product.setCategory(productEntity.getCategory());
			product.setDescription(productEntity.getDescription());
			product.setPrice(productEntity.getPrice());
			product.setQuantity(productEntity.getQuantity());

			return ProductRepo.save(product); // ✅ return here
		}).orElse(productEntity);
	}

	@Override
	public void deleteById(Long id) {
		if (!ProductRepo.existsById(id)) {
			throw new OutOfStockException("Product not found with ID: " + id);
		}
		ProductRepo.deleteById(id);
	}

    public void saveCSV(MultipartFile file) {
        try {
            List<ProductEntity> products = CSVHelper.csvToProducts(file);
            ProductRepo.saveAll(products);
        } catch (Exception e) {
            throw new RuntimeException("Could not store CSV data: " + e.getMessage());
        }
    }

	 

}
