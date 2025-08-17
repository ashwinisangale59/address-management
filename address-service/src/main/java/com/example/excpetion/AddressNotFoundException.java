package com.example.excpetion;

public class AddressNotFoundException extends RuntimeException {
	
	public AddressNotFoundException(Long id) {
		super("Address not found for ID: " + id);
	}

/*
 * public AddressNotFoundException(String string) {
 * super("Address not found for ID: " + string); }
 * 
 * 
 */
}