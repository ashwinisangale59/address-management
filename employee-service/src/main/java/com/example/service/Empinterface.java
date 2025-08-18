package com.example.service;

import java.util.List;

import com.example.dto.EmployeeResponseDTO;
import com.example.entity.Employee;

public interface Empinterface {

	//Employee createEmp(Employee emp, String empName);

	Employee updateEmp(long id, Employee emp);

	EmployeeResponseDTO getEmployeeById(long id);

	List<EmployeeResponseDTO> getAllEmployees();

	Employee createEmp(Employee emp);

	String deleteEmployee(long id);



}
