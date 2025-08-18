package com.example.product_service.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity
@Table(name = "products")
//uniqueConstraints = @UniqueConstraint(columnNames = {"name", "category"}))

public class ProductEntity {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long id;
     
	@NotBlank(message = "Product name is required.")
	private String name;

	@NotBlank(message = "Category is required.")
	private String category;

	@Size(max = 200, message = "Description can't exceed 200 characters.")
	private String description;

	@NotNull(message = "Price is required.")
	@DecimalMin(value = "0.1", inclusive = true, message = "Price must be greater than 0.")
	private Double price;

	@NotNull(message = "Quantity is required.")
	@Min(value = 1, message = "Quantity must be at least 1.")
	private Integer quantity;

	// Getters and setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
