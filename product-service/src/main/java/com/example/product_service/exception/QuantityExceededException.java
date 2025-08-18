package com.example.product_service.exception;

public class QuantityExceededException extends RuntimeException {

	public QuantityExceededException(String message) {
		super(message +"Quantity must be greater than 0.");
	}
 
}
