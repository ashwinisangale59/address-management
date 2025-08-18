package com.example.product_service.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.product_service.entity.ProductEntity;
import com.example.product_service.service.ProductService;

@RestController
@RequestMapping("/product")

public class ProductController {
	@Autowired
	ProductService productService;

	@PostMapping("/save")
	public ResponseEntity<?> saveProduct(@Valid @RequestBody ProductEntity productEntity) {

		ProductEntity save = productService.save(productEntity);
		return ResponseEntity.ok("Product saved succssfully.");

	}

	@PostMapping("/saveAll")
	public List<ProductEntity> getAll(@Valid @RequestBody List<ProductEntity> productEntity) {
		return productService.saveAll(productEntity);

	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getProduct(@PathVariable Long id) {

		ProductEntity product = productService.getProduct(id);
		return ResponseEntity.ok(product);

	}

	@GetMapping("/getAllproducts")
	public List<ProductEntity> getAllProduct() {
		return productService.getAllProducts();

	}

	@PutMapping("/update/{id}")
	public ResponseEntity<ProductEntity> updateProduct(@Valid @PathVariable Long id,
			@RequestBody ProductEntity productEntity) {
		ProductEntity updated = productService.update(id, productEntity);
		return ResponseEntity.ok(updated);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable Long id) {
		productService.deleteById(id);
	}

	
	  //CSV file Save Api
	  
	  @PostMapping("/upload-csv")
	    public ResponseEntity<String> uploadCSV(@RequestParam MultipartFile file) {
	        if (file.isEmpty()) {
	            return ResponseEntity.badRequest().body("Please upload a valid CSV file.");
	        }
	        try {
	        	productService.saveCSV(file);
	            return ResponseEntity.ok("CSV data uploaded and saved successfully!");
	        } catch (Exception e) {
	            return ResponseEntity.status(500).body("Failed to upload CSV: " + e.getMessage());
	        }
	    }
	
}
