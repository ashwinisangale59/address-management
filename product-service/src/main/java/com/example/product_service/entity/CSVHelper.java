package com.example.product_service.entity;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.example.product_service.entity.ProductEntity;
import com.example.product_service.exception.DuplicateProduct;
import com.example.product_service.repo.ProductRepo;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Component
public class CSVHelper {
	@Autowired
	private ProductRepo productRepo;
	
    public  List<ProductEntity> csvToProducts(MultipartFile file) {
        List<ProductEntity> products = new ArrayList<>();
        try (
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8));
            CSVParser csvParser = new CSVParser(reader,
                    CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim())
        ) {
            for (CSVRecord record : csvParser) {
                ProductEntity product = new ProductEntity();
                product.setName(record.get("name"));
                product.setCategory(record.get("category"));
                product.setDescription(record.get("description"));
                product.setPrice(Double.parseDouble(record.get("price")));
                product.setQuantity(Integer.parseInt(record.get("quantity")));
                
                if (productRepo.findByName(product.getName()).isPresent()) {
                    throw new DuplicateProduct(product.getName());
                }
                products.add(product);
                
            }
        } catch (DuplicateProduct e) {
            throw new DuplicateProduct("duplicate data find in CSV file: " + e.getMessage());
        } catch (IOException e1) { 
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        return products;
    }
}

