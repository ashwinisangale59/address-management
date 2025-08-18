package com.example.mapper;

import com.example.dto.EmployeeResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

import com.example.dto.AddressDTO;
import com.example.entity.Employee;
import com.example.entity.EntityAddress;

public class EmployeeMapper {
    public static EmployeeResponseDTO toDTO(Employee employee) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(employee.getId());
        dto.setEmpName(employee.getEmpName());
        dto.setEmail(employee.getEmail());
        dto.setPhoneNumber(employee.getPhoneNumber());
        dto.setDept(employee.getDept());
        dto.setDesignation(employee.getDesignation());
        dto.setSalary(employee.getSalary());
        dto.setDateOfJoining(employee.getDateOfJoining());
        dto.setStatus(employee.getStatus());

        EntityAddress address = employee.getAddress();
        if (address != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setId(address.getId());
            addressDTO.setStreet(address.getStreet());
            addressDTO.setCity(address.getCity());
            addressDTO.setState(address.getState());
            addressDTO.setZipCode(address.getZipCode());
            addressDTO.setCountry(address.getCountry());
            dto.setAddress(addressDTO);
        }

        return dto;
    }
    
    public static List<EmployeeResponseDTO> toDTO(List<Employee> employees) {
        return employees.stream()
                        .map(EmployeeMapper::toDTO)
                        .collect(Collectors.toList());
    }

}
