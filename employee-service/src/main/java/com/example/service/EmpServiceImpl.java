package com.example.service;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.example.dto.EmployeeResponseDTO;
import com.example.entity.Employee;
import com.example.entity.EntityAddress;
import com.example.exception.DuplicateEmployeeNameException;
import com.example.exception.EmployeeDataNotFoundException;
import com.example.exception.EmployeeNotFoundException;
import com.example.mapper.AddressClient;
import com.example.mapper.EmployeeMapper;
import com.example.repo.EmpRepository;


@Service
public class EmpServiceImpl implements Empinterface {
	@Autowired
	private EmpRepository empRepository;
	/*
	 * @Autowired RestTemplate restTemplate;
	 */
	@Autowired
	private AddressClient addressClient;

	public EntityAddress getAddressById(Long id) {
	    try {
	        return addressClient.getAddressById(id);
	    } catch (Exception ex) {
	        throw new RuntimeException("Address not found with id: " + id);
	    }
	}

	
	/*
	 * private final String ADDRESS_SERVICE_URL =
	 * "http://address-service/address/{id}\r\n" + "";
	 */
	
	/*
	 * @Value("${address.service.url}") private String ADDRESS_SERVICE_URL;
	 * 
	 * public EntityAddress getAddressById(Long id) { String url =
	 * ADDRESS_SERVICE_URL + "/" + id; try { ResponseEntity<EntityAddress> response
	 * = restTemplate.getForEntity(url, EntityAddress.class); return
	 * response.getBody(); } catch (HttpClientErrorException.NotFound ex) { throw
	 * new RuntimeException("Address not found with id: " + id); } }
	 */
	@Override
	public EmployeeResponseDTO getEmployeeById(long id) {
	    Employee employee = empRepository.findById(id)
	        .orElseThrow(() -> new EmployeeNotFoundException(id));
	    return EmployeeMapper.toDTO(employee);
	}



	@Override
	public List<EmployeeResponseDTO> getAllEmployees() {
	    List<Employee> emp = empRepository.findAll();
	    if (emp.isEmpty()) {
	        throw new EmployeeDataNotFoundException("No employee data found.");
	    }
	    return EmployeeMapper.toDTO(emp);
	}

	@Override
	public Employee createEmp(Employee emp) {
		if (empRepository.existsByEmpName(emp.getEmpName())) {
			throw new DuplicateEmployeeNameException(emp.getEmpName());
		}

		if (emp.getAddress() == null) {
			throw new IllegalArgumentException("Address is required for employee");
		}

		return empRepository.save(emp);
	}


	@Override
	@Transactional
	public Employee updateEmp(long id, Employee emp) {
	    Employee existing = empRepository.findById(id)
	            .orElseThrow(() -> new EmployeeNotFoundException(id));

	    existing.setEmpName(emp.getEmpName());
	    existing.setPhoneNumber(emp.getPhoneNumber());
	    existing.setDateOfJoining(emp.getDateOfJoining());
	    existing.setDept(emp.getDept());
	    existing.setDesignation(emp.getDesignation());
	    existing.setEmail(emp.getEmail());
	    existing.setSalary(emp.getSalary());
	    existing.setStatus(emp.getStatus());

	    // Update address safely
	    EntityAddress existingAddress = existing.getAddress();
	    EntityAddress newAddress = emp.getAddress();

	    if (existingAddress != null && newAddress != null) {
	        existingAddress.setStreet(newAddress.getStreet());
	        existingAddress.setCity(newAddress.getCity());
	        existingAddress.setState(newAddress.getState());
	        existingAddress.setZipCode(newAddress.getZipCode());
	        existingAddress.setCountry(newAddress.getCountry());
	    } else if (newAddress != null) {
	        existing.setAddress(newAddress);
	    }

	    return empRepository.save(existing);
	}


	@Override
	public String deleteEmployee(long id) {
	    Employee employee = empRepository.findById(id)
	            .orElseThrow(() -> new EmployeeNotFoundException(id));

	    empRepository.delete(employee);

	    return "Employee with ID " + id + " deleted successfully.";
	}

}
