package com.example.product_service.exception;

import java.time.LocalDateTime;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler<ProductNotFound> {

	@ExceptionHandler
	public ResponseEntity<ErrorResponse> invaildQuntity(QuantityExceededException q,HttpServletRequest req){
		ErrorResponse error = new ErrorResponse();
		error.setTimestamp(LocalDateTime.now());
		error.setStatus(HttpStatus.BAD_REQUEST.value());
		error.setMessage(q.getMessage());
		error.setError("Invaild Quntity Request");
		error.setPath(req.getRequestURI());
		return new ResponseEntity<ErrorResponse>(error,HttpStatus.BAD_REQUEST);
		
	}

	@ExceptionHandler
	public ResponseEntity<ErrorResponse> productDuplicate(DuplicateProduct duplicateProduct,
			HttpServletRequest request) {
		ErrorResponse error = new ErrorResponse();
		error.setTimestamp(LocalDateTime.now());
		error.setError("Duplicate");
		error.setStatus(HttpStatus.CONFLICT.value());
		error.setMessage(duplicateProduct.getMessage());
		error.setPath(request.getRequestURI());
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);

	}

	public ResponseEntity<ErrorResponse> productNotFound(ProductNotFound product, HttpServletRequest request) {
		ErrorResponse error = new ErrorResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "NOT_FOUND",
				((ErrorResponse) product).getMessage(), request.getRequestURI());
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);

	}

}
