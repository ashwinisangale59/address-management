package com.example.product_service.exception;

public class OutOfStockException extends RuntimeException {
	public  OutOfStockException(Long id) {
		super("Product not found for this id."+ id);
	}

	public OutOfStockException(String string) {
		super("Product not found for this id."+ string);
	}

}
