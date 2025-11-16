package com.example.ems_junit.service;

import com.example.ems_junit.model.Employee;
import com.example.ems_junit.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repo;

    @InjectMocks
    private EmployeeServiceImpl service;

    private Employee employee;

    @BeforeEach
    void setUp(){
        employee = new Employee(1L,"Thomas","Backend");
    }

    @Test
    void testGetEmployeeById_found(){
        when(repo.findById(1L)).thenReturn(Optional.of(employee));

        Employee actual = service.getEmployeeById(1L);

        assertEquals("Thomas",actual.getName());
        assertEquals("Backend",actual.getDepartment());
    }

    @Test
    void testGetEmployeeById_notFound(){
        when(repo.findById(2L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,()->service.getEmployeeById(2L));
    }

    @Test
    void testGetEmployeeByDepartment_success(){
        when(repo.findByDepartment("Backend")).thenReturn(List.of(employee));

        List<Employee> actual = service.getEmployeesByDepartment("Backend");

        assertEquals(1,actual.size());
        assertEquals("Thomas",actual.get(0).getName());
    }
}
