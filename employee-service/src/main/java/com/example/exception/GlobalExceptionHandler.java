package com.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeNotFoundException.class)

	public ResponseEntity<String> handleEmployeeNotFound(EmployeeNotFoundException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(DuplicateEmployeeNameException.class)

	public ResponseEntity<String> handleEmployeeExist(DuplicateEmployeeNameException e) {
		return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);

	}

	@ExceptionHandler(EmployeeDataNotFoundException.class)
	public ResponseEntity<String> handleEmployeeData(EmployeeDataNotFoundException em) {
		return new ResponseEntity<>(em.getMessage(), HttpStatus.NOT_FOUND);

	}

}
