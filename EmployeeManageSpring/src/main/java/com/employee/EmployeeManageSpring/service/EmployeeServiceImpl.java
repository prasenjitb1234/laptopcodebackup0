package com.employee.EmployeeManageSpring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.EmployeeManageSpring.entities.Employee;
import com.employee.EmployeeManageSpring.repository.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepo employeeRepo;

	@Override
	public List<Employee> getAllEmployees() {

		return employeeRepo.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) {

		return employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee Does not Exist !"));
	}

	@Override
	public Employee createEmployee(Employee employee) {

		return employeeRepo.save(employee);
	}

	@Override
	public Employee updateEmployee(int id, Employee updatedEmployee) {

		Employee employee = getEmployeeById(id);

		employee.setFirstName(updatedEmployee.getFirstName());
		employee.setLastName(updatedEmployee.getLastName());
		employee.setDept(updatedEmployee.getDept());
		employee.setSalary(updatedEmployee.getSalary());
		employee.setGender(updatedEmployee.getGender());

		return employeeRepo.save(employee);
	}

	@Override
	public void deleteEmployee(int id) {

		employeeRepo.deleteById(id);

	}

}
