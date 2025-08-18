package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.dto.EmployeeResponseDTO;
import com.example.entity.Employee;
import com.example.mapper.EmployeeMapper;
import com.example.service.EmpServiceImpl;

@RestController
@RequestMapping("/employees")

public class EmpRestController {

	@Autowired
	private EmpServiceImpl empservice;


	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {
		EmployeeResponseDTO employeeDTO = empservice.getEmployeeById(id);
		return ResponseEntity.ok(employeeDTO);
	}

	@GetMapping("/all")
	public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
		List<EmployeeResponseDTO> employees = empservice.getAllEmployees();
		return ResponseEntity.ok(employees);
	}

	/*
	 * @PostMapping("/save") public Employee createEmp(@Valid @RequestBody Employee
	 * emp) { Employee employee = empservice.createEmp(emp); return employee;
	 * 
	 * }
	 */
	
	@PostMapping("/save")
	public ResponseEntity<EmployeeResponseDTO> createEmployee(@RequestBody Employee employee) {
	    Employee savedEmployee = empservice.createEmp(employee);
	    EmployeeResponseDTO responseDTO = EmployeeMapper.toDTO(savedEmployee);
	    return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
	}

	

	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmp(@PathVariable long id, @RequestBody Employee emp) {
		return ResponseEntity.ok(empservice.updateEmp(id, emp));

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
	    String message = empservice.deleteEmployee(id);
	    return ResponseEntity.ok(message);
	}


}
