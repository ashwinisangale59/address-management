package com.example.product_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.example.product_service.entity.ProductEntity;

public interface ProductService {

	public ProductEntity save(ProductEntity productEntity);

	ProductEntity getProduct(Long id);

	public List<ProductEntity> saveAll(List<ProductEntity> productEntity);

	public List<ProductEntity> getAllProducts();

	public ProductEntity update(Long id, ProductEntity productEntity);

	void deleteById(Long id);

	public void saveCSV(MultipartFile file);
}