package com.example.exception;

public class EmployeeDataNotFoundException extends RuntimeException {
	public EmployeeDataNotFoundException(String mesage) {
		super(mesage);
	}

}
