package com.employee.EmployeeManageSpring.service;

import java.util.List;

import com.employee.EmployeeManageSpring.entities.Employee;

public interface EmployeeService {
	
	List<Employee> getAllEmployees();
	
	Employee getEmployeeById(int id);
	
	Employee createEmployee(Employee employee);
	
	Employee updateEmployee(int id, Employee employee);
	
	void deleteEmployee(int id);
	
	
}
