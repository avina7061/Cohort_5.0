package com.Avina.SpringBootWeb.services;


import com.Avina.SpringBootWeb.dto.EmployeeDTO;
import com.Avina.SpringBootWeb.entities.EmployeeEntity;
import com.Avina.SpringBootWeb.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    public final EmployeeRepository employeeRepository;
    public final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }


    public EmployeeDTO getEmployeeById(Long empId) {

        EmployeeEntity employee = employeeRepository.findById(empId).orElse(null);

        if (employee == null) {
            return null;
        }

        return modelMapper.map(employee, EmployeeDTO.class);
    }

    public List<EmployeeDTO> getAllEmployee() {
        return employeeRepository.findAll()
                .stream()
                .map(employee -> modelMapper.map(employee, EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO) {
        EmployeeEntity employee = modelMapper.map(employeeDTO, EmployeeEntity.class);
        EmployeeEntity emp = employeeRepository.save(employee);

        return modelMapper.map(emp, EmployeeDTO.class);
    }

}
