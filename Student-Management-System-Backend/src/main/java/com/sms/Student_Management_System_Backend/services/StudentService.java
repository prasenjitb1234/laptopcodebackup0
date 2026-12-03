package com.sms.Student_Management_System_Backend.services;

import java.util.List;

import com.sms.Student_Management_System_Backend.entities.Student;

public interface StudentService {
	
	public List<Student> getAllStudents();
	
	public Student createStudent(Student student);
	
	Student getStudentById(int id);
	
	Student updateStudent(int id, Student student);
	
	void deleteStudent(int id);
	
}
