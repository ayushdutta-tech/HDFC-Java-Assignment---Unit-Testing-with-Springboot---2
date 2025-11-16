package com.example.ems_junit.service;

import com.example.ems_junit.model.Employee;
import com.example.ems_junit.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private final EmployeeRepository repo;

    public EmployeeServiceImpl(EmployeeRepository repo){
        this.repo = repo;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return repo.save(employee);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee doesn't exist for id : " + id));
    }

    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        return repo.findByDepartment(department);
    }
}
