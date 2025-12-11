package com.restapi.employee.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restapi.employee.dto.ResponseDto;
import com.restapi.employee.entity.Employee;

import com.restapi.employee.service.Employeeservice;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1")

public class EmployeeController {
	@Autowired
	Employeeservice service;

    @PostMapping("/employee")
    @Operation(summary = "save a record")   // what type of operation this method is performing 
    @ResponseStatus(value = HttpStatus.CREATED)
   public ResponseDto save(@RequestBody Employee employee) {
    return service.save(employee);	
    }
    
    
    @GetMapping("/employee")
    @Operation(summary = "Fetch a record")
    @ResponseStatus(value = HttpStatus.OK)
    public ResponseDto  fetchAll() {
    	return service.fetchAll();
    
}
    @GetMapping("/employee/{id}")
    @Operation(summary = "Fetch By Id ")
    @ResponseStatus(value = HttpStatus.OK)
    public ResponseDto fetchById(@PathVariable Integer id) {
    	return service.fetchById(id);
    	
    }
    @GetMapping("/employee/department/{dept}")
    @Operation(summary = "Fetch By Department ")
    @ResponseStatus(value = HttpStatus.OK)
    public ResponseDto fetchByDepartment(@PathVariable String dept) { // if method not there we can create method futher spring boot will take care  
    	return service.fetchByDepartment(dept);
    	
    }
   @DeleteMapping("/employee/{id}")
   @Operation(summary = "Delete a Record ")
   @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public  void deleteById(@PathVariable Integer id) {  //no need to send any value so void 
    	service.deleteById(id);
    }
   
   
   @PutMapping("/employee/{id}")
   @Operation(summary = "Updtae record Copmpletely")
   public ResponseDto updateCompletely( @PathVariable Integer id ,@RequestBody Employee employee) {
	   return service.updateCompletely(id,employee);
	   
   }
   @PatchMapping("/employee/{id}")
   @Operation(summary = "Updtae record Copmpletely")
   public ResponseDto updatePartially( @PathVariable Integer id ,@RequestBody Employee employee) {
	   return service.updatePartially(id,employee);
	   
   }
    
    }
