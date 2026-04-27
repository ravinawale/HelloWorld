package com.example.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Employee;
import com.example.service.EmployeeService;

@RestController
public class HelloController {
	
	EmployeeService employeeService;
	
	HelloController(EmployeeService employeeService_ ){
		employeeService = employeeService_;
	}
	
	@GetMapping("/employee")
	public ResponseEntity<List<Employee>> getEmployees(){
		return new ResponseEntity<>(employeeService.getAllEmployees(), HttpStatus.OK);
	}
	
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee> getEmployee(@PathVariable int id){
		return new ResponseEntity<>(employeeService.getEmployee(id), HttpStatus.OK);
	}
}
