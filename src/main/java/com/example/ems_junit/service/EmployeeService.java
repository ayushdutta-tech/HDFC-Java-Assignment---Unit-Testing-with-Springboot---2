package com.example.ems_junit.service;

import com.example.ems_junit.model.Employee;

import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Employee employee);
    Employee getEmployeeById(Long id);
    List<Employee> getEmployeesByDepartment(String department);
}
