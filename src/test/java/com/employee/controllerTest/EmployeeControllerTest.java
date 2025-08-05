package com.employee.controllerTest;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

@WebMvcTest
public class EmployeeControllerTest {

	@MockBean
	EmployeeService service;

	@Autowired
	MockMvc mockmvc;

	ObjectMapper mapper = new ObjectMapper();
	ObjectWriter writer = mapper.writer();

	List<Employee> list = new ArrayList<>();

	@BeforeEach
	public void setUp() {

		list.add(new Employee(123, "Yashavanth", "yash@gmail.com"));
		list.add(new Employee(124, "Pavan", "pavan@gmail.com"));
		list.add(new Employee(125, "Hrushal", "hrushal@gmail.com"));
		list.add(new Employee(126, "Priyanka", "priya@gmail.com"));
		list.add(new Employee(127, "Pooja", "pooja@gmail.com"));

		Collections.sort(list, (o1, o2) -> o1.getId() - o2.getId());
	}

	@Test
	void getAllEmployeesTest() throws Exception {
		when(service.getAllEmployees()).thenReturn(list);

		mockmvc.perform(get("/employee").accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(jsonPath("$", Matchers.hasSize(5)))
				.andExpect(jsonPath("$[0].id", Matchers.is(list.get(0).getId())))
				.andExpect(jsonPath("$[2].name", Matchers.is(list.get(2).getName())))
				.andExpect(jsonPath("$[1].email", Matchers.is(list.get(1).getEmail())));

	}

	@Test
	void getEmployeesByIdTest() throws Exception {
		Employee emp = new Employee(128, "Harshitha", "harsh@gmail.com");
		when(service.getEmployeeById(128)).thenReturn(emp);
		mockmvc.perform(get("/employee/128").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(jsonPath("$.id", Matchers.is(emp.getId())))
				.andExpect(jsonPath("$.name", Matchers.is(emp.getName())))
				.andExpect(jsonPath("$.email", Matchers.is(emp.getEmail())));

	}

	@Test
	void saveEmployeeTest() throws Exception {
		Employee emp = new Employee(128, "Harshitha", "harsh@gmail.com");

		String employeeAsString = writer.writeValueAsString(emp);

		when(service.addEmployee(emp)).thenReturn(emp);

		mockmvc.perform(post("/employee/add").contentType(MediaType.APPLICATION_JSON).content(employeeAsString))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.id", Matchers.is(emp.getId())))
				.andExpect(jsonPath("$.name", Matchers.is(emp.getName())))
				.andExpect(jsonPath("$.email", Matchers.is(emp.getEmail())));
	}

	@Test
	void updateEmployeeTest() throws Exception {

		Employee emp = new Employee(128, "Harshitha", "harsh@gmail.com");

		String employeeAsString = writer.writeValueAsString(emp);

		when(service.updateEmployee(emp)).thenReturn(emp);

		mockmvc.perform(put("/employee").contentType(MediaType.APPLICATION_JSON).content(employeeAsString))
				.andExpect(status().isAccepted())
				.andExpect(jsonPath("$.id", Matchers.is(emp.getId())))
				.andExpect(jsonPath("$.name", Matchers.is(emp.getName())))
				.andExpect(jsonPath("$.email", Matchers.is(emp.getEmail())));
	}

}
