package com.example.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.model.Employee;

@Service
public class EmployeeService {
	private final Map<Integer,Employee> employees = new HashMap<>();

    public void addEmployee(Employee emp) {
    	employees.put(emp.getId(), emp);
    }

    public List<Employee> getAllEmployees() {
    	return employees.entrySet().stream()
    	.map(entry -> entry.getValue())
    	.collect(Collectors.toList());
    }
    
    public Employee getEmployee(int id) {
    	return employees.get(id);
    }
	
}
