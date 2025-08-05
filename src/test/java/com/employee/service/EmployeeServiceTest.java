package com.employee.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.employee.model.Employee;
import com.employee.repository.EmployeeRepository;


@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

	@Mock
	EmployeeRepository repo;
	
	@InjectMocks
	EmployeeService service;
	
	List<Employee> list = new LinkedList<>();
	
	@BeforeEach
	void setUp() throws Exception {
		list.add(new Employee(121, "Yashavanth", "yash@gmail.com"));
		list.add(new Employee(122, "Pavan", "pavan@gmail.com"));
		list.add(new Employee(123, "Hrushal", "hrushal@gmail.com"));
		list.add(new Employee(124, "Priyanka", "priya@gmail.com"));
		list.add(new Employee(125, "Pooja", "pooja@gmail.com"));

		Collections.sort(list, (o1, o2)-> o1.getId() - o2.getId());
		
	}

	@AfterEach
	void tearDown() throws Exception {
		list = null;
	}

	@Test
	void getEmployeeByIdtest() {
//		Employee emp = new Employee(126, "Harshitha", "harsh@gmail.com");
//		list.add(emp);
//		when(service.getEmployeeById(126)).thenReturn(list.get(5));
//	
//		Employee actual = service.getEmployeeById(126);
//		assertEquals(125, actual.getId());
//		assertEquals("Harshitha", actual.getName());
		
		
		Employee emp = new Employee(126, "Harshitha", "harsh@gmail.com");
		service.addEmployee(emp);
		Employee actual = service.getEmployeeById(126);
	
		assertEquals(emp.getEmail(), actual.getEmail());

	}
	


	@Test
	void getAllEmployeesTest() {
		when(service.getAllEmployees()).thenReturn(list);
		
		List<Employee> actualList = service.getAllEmployees();
		assertEquals(list, actualList);
		assertEquals(list.size(), actualList.size());
		assertEquals(list.get(0), actualList.get(0));
		assertEquals(list.get(0).getEmail(), actualList.get(0).getEmail());
	}
	
	@Test
	void saveEmployeeTest() { 
		Employee emp = new Employee(128, "Harshitha", "harsh@gmail.com");

		when(service.addEmployee(emp)).thenReturn(emp);
		
		Employee recordSaved = service.addEmployee(emp);
		
		assertEquals(emp, recordSaved);
		assertEquals(emp.getId(), recordSaved.getId());
		assertEquals(emp.getName(), recordSaved.getName());
		assertEquals(emp.getEmail(), recordSaved.getEmail());
	}
	
	@Test
	void updateEmployeeTest() throws Exception { 
		Employee emp = new Employee(125, "Harshitha", "harsh@gmail.com");

		when(service.updateEmployee(emp)).thenReturn(emp);
		Employee recordUpdated = service.updateEmployee(emp);
		
		assertEquals(emp, recordUpdated);
		assertEquals(emp.getId(), recordUpdated.getId());
		assertEquals(emp.getName(), recordUpdated.getName());
		assertEquals(emp.getEmail(), recordUpdated.getEmail());
	}
}
