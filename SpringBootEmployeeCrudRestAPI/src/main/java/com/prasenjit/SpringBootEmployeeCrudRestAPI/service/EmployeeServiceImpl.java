package com.prasenjit.SpringBootEmployeeCrudRestAPI.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prasenjit.SpringBootEmployeeCrudRestAPI.entity.Employee;
import com.prasenjit.SpringBootEmployeeCrudRestAPI.repo.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }
}
