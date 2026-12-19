package com.Avina.SpringBootWeb.controllers;


import com.Avina.SpringBootWeb.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/employee")
public class EmployeeController {

    @GetMapping(path = "/getSecretMessage")
    public String getMySuperSecretMessage(){
        return "Secret message : HR$#54JSH72#$";
    }

    @GetMapping("/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId){
        return new EmployeeDTO(employeeId,true,"avinash","avinashchy73@gmail.com", LocalDate.of(2024,05,01),22);
    }
/*
 Note: I am not manually converting the Java object into JSON. Jackson automatically converts the Java object into JSON,
 and the browser displays the JSON response on the screen.
*/

    @GetMapping(path = "/employees")
    public String getAllEmployees(@RequestParam(required = false) int age, @RequestParam(required = false) String sortBy){
        return "Hi age: "+age+" "+sortBy;
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee){
        inputEmployee.setId(100L);
        return inputEmployee;
    }

    @PutMapping
    public String updateEmployeeById(){
       return "Hello from PUT";
    }
}
