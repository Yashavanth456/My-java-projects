package com.employee.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.employee.model.Employee;


@DataJpaTest
class EmployeeRepositoryTest {

	
	@Autowired
	EmployeeRepository repo;
	
	List<Employee> list = new LinkedList<>();
	
	@BeforeEach
	void setUp() throws Exception {
		
		list.add(new Employee(121, "Yashavanth", "yash@gmail.com"));
		list.add(new Employee(122, "Pavan", "pavan@gmail.com"));
		list.add(new Employee(123, "Hrushal", "hrushal@gmail.com"));
		list.add(new Employee(124, "Priyanka", "priya@gmail.com"));
		list.add(new Employee(125, "Pooja", "pooja@gmail.com"));
		
		Collections.sort(list, (o1,o2)-> o1.getId()-o2.getId());
		repo.saveAll(list);
	}

	@AfterEach
	void tearDown() throws Exception {
		repo.deleteAll();
	}

	@Test
	void getAllEmployeesTest() {
		List<Employee> actualList = repo.findAll();
		
		assertEquals(list, actualList);
		assertEquals(list.size(), actualList.size());
		assertEquals(list.get(0), actualList.get(0));
		assertEquals(list.get(0).getEmail(), actualList.get(0).getEmail());
	}
	
	@Test
	void getEmployeeByIdTest() {
		
	Employee emp = new Employee(126, "Harshitha", "harsh@gmail.com");
		repo.save(emp);
		Employee actual = repo.findById(126).get();
	
		assertEquals(emp.getEmail(), actual.getEmail());
	}

	@Test
	void SaveEmployeeTest() {
		Employee emp = new Employee(127, "Sanjay", "sanju@gmail.com");
		Employee recordSaved = repo.save(emp);
		
		assertEquals(emp, recordSaved);
		assertEquals(emp.getId(), recordSaved.getId());
		assertEquals(emp.getName(), recordSaved.getName());
	}
	
	@Test
	void deleteEmployeeTest() {
		repo.deleteById(125);
		
	}

}
