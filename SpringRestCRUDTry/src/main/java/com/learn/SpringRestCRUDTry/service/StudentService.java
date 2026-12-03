package com.learn.SpringRestCRUDTry.service;

import java.util.List;

import com.learn.SpringRestCRUDTry.entities.Student;

public interface StudentService {
	
	// get all students
	List<Student> getAllStudents();
	
	// create student
	Student createStudent(Student student);
	
	// get student by id
	Student getStudentById(int id);
	
	// update student by id 
	
	Student updateStudent(int id, Student student);
	
	// delete student by id 
	
	void deleteStudent(int id);
	
	
	
	
	
}
