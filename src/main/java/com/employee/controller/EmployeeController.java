package com.employee.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import com.employee.model.Employee;
import com.employee.service.EmployeeService;

@RestController

@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	EmployeeService service;

	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	public List<Employee> getAllEmployee() {
		return service.getAllEmployees();
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	public Employee getAllEmployeeById(@PathVariable int id) {
		return service.getEmployeeById(id);
	}

	@PostMapping("/add")
	@ResponseStatus(HttpStatus.CREATED)
	public Employee addEmployee(@RequestBody Employee employee) {
		return service.addEmployee(employee);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.ACCEPTED)
	public void deleteEmployee(@PathVariable int id) {
		service.deleteEmployee(id);

	}
	
	@PutMapping
	@ResponseStatus(HttpStatus.ACCEPTED)
	public Employee updateEmployee(@RequestBody Employee emp) throws Exception {
		return service.updateEmployee(emp);

	}

}
