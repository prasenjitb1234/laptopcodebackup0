package com.sms.Student_Management_System_Backend.services;

import java.util.List;

import com.sms.Student_Management_System_Backend.entities.Department;

public interface DepartmentService {
	
	public List<Department> getAllDepartments();
	
	public Department createDepartment(Department department);
	
	Department getDepartmentById(int id);
	
	void deleteDepartment(int id);

	
}
