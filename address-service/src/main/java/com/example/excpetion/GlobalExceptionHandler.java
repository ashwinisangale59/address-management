package com.example.excpetion;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler
	public ResponseEntity<String> addresnotfound(AddressNotFoundException addressNotFoundException) {
		return new ResponseEntity<>(addressNotFoundException.getMessage(), HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler
	public ResponseEntity<String> addresdata( AddressDataNotFoundException ad) {
		return  new ResponseEntity<>(ad.getMessage(), HttpStatus.NOT_FOUND);

	}

}
