package com.example.exception;


public class DuplicateEmployeeNameException extends RuntimeException {
	
	public DuplicateEmployeeNameException(String empName) {
		super (" This Employee Details already exists: "+ empName);
	}

}
