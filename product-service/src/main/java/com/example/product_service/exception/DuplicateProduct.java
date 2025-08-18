package com.example.product_service.exception;


public class DuplicateProduct extends RuntimeException  {
	
	  public DuplicateProduct(String message) {
	        super("Product details is dupliacte for this: " + message);
	    }
}
