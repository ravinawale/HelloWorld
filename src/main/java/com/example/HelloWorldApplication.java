package com.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.model.Employee;
import com.example.service.EmployeeService;

@SpringBootApplication
public class HelloWorldApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloWorldApplication.class, args);
	}
	
	@Bean
    CommandLineRunner init(EmployeeService employeeService) {
        return args -> {
        	employeeService.addEmployee(new Employee(1, "Ravindra" , "Dev"));
        	employeeService.addEmployee(new Employee(2, "Employee 2" , "Dev"));
        	employeeService.addEmployee(new Employee(3, "Employee 3" , "QA"));
        	employeeService.addEmployee(new Employee(4, "Employee 4" , "Dev"));
        	employeeService.addEmployee(new Employee(5, "Employee 5" , "QA"));
        	employeeService.addEmployee(new Employee(6, "Employee 6" , "DevOps"));
        };
    }

}
