package com.Avina.SpringBootWeb.controllers;


import com.Avina.SpringBootWeb.dto.EmployeeDTO;
import com.Avina.SpringBootWeb.entities.EmployeeEntity;
import com.Avina.SpringBootWeb.repositories.EmployeeRepository;
import com.Avina.SpringBootWeb.services.EmployeeService;
import jakarta.persistence.Entity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/getSecretMessage")
    public String getMySuperSecretMessage(){
        return "Secret message : HR$#54JSH72#$";
    }

    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId){
        return employeeService.getEmployeeById(employeeId);
    }
/*
 Note: I am not manually converting the Java object into JSON. Jackson automatically converts the Java object into JSON,
 and the browser displays the JSON response on the screen.
*/

    @GetMapping(path = "/employees")
    public List<EmployeeDTO> getAllEmployees(@RequestParam(required = false) Integer age, @RequestParam(required = false) String sortBy){
        return employeeService.getAllEmployee();
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee){
       return employeeService.createNewEmployee(inputEmployee);
    }

    @PutMapping
    public String updateEmployeeById(){
       return "Hello from PUT";
    }
}
