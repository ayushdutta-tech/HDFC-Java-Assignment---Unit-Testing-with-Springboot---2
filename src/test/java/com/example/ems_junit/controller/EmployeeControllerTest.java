package com.example.ems_junit.controller;

import com.example.ems_junit.model.Employee;
import com.example.ems_junit.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class EmployeeControllerTest {

    private MockMvc mockMvc;

    @Mock
    private EmployeeService service;

    @InjectMocks
    private EmployeeController controller;

    private Employee emp;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        emp = new Employee(1L, "Thomas", "IT");
    }

    @Test
    void testGetEmployeeById_success() throws Exception {
        when(service.getEmployeeById(1L)).thenReturn(emp);

        mockMvc.perform(get("/employees/get/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(emp.getId()))
                .andExpect(jsonPath("$.name").value(emp.getName()))
                .andExpect(jsonPath("$.department").value(emp.getDepartment()));
    }

    @Test
    void testGetEmployeesByDepartment_success() throws Exception {
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "Thomas", "IT"),
                new Employee(2L, "Alice", "IT")
        );

        when(service.getEmployeesByDepartment("IT")).thenReturn(employees);

        mockMvc.perform(get("/employees/dept/IT")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].department").value("IT"))
                .andExpect(jsonPath("$[1].name").value("Alice"));
    }
}
