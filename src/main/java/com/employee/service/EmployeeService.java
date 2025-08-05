package com.employee.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.stereotype.Service;

import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository repo;

	public List<Employee> getAllEmployees() {
		return repo.findAll();
	}

	public Employee addEmployee(Employee employee) {
		return repo.save(employee);
	}

	public Employee getEmployeeById(Integer id) {
		return repo.findById(id).get();
	}

	public Employee updateEmployee(Employee emp) throws Exception {
		if (repo.existsById(emp.getId())) {
			return repo.save(emp);
		} else {
			throw new Exception("Employee not found");
		}
	}
	public void deleteEmployee (Integer id){
		repo.deleteById(id);
	}
}
