package com.sms.Student_Management_System_Backend.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sms.Student_Management_System_Backend.entities.Department;
import com.sms.Student_Management_System_Backend.exceptions.ResourseNotFoundException;
import com.sms.Student_Management_System_Backend.repositories.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService{
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	
	@Override
	public List<Department> getAllDepartments() {
		
		return departmentRepository.findAll();
	}


	@Override
	public Department createDepartment(Department department) {
		
		return departmentRepository.save(department);
	}


	@Override
	public Department getDepartmentById(int id) {
		
		return departmentRepository.findById(id)
				.orElseThrow(() -> new ResourseNotFoundException("Department not found with id : " + id));
	}
	
	@Override
	public void deleteDepartment(int id) {
	    Department dept = departmentRepository.findById(id)
	        .orElseThrow(() -> new ResourseNotFoundException("Cannot delete. Department not found with id: " + id));

	    // Detach this department from all its courses first
	    if (dept.getCourses() != null) {
	        dept.getCourses().forEach(course -> course.setDepartment(null));
	    }

	    departmentRepository.delete(dept);
	}



}
