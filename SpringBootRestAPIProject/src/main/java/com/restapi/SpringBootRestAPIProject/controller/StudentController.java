package com.restapi.SpringBootRestAPIProject.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restapi.SpringBootRestAPIProject.entity.Student;
import com.restapi.SpringBootRestAPIProject.repository.StudentRepository;

@RestController
public class StudentController {

	@Autowired
	StudentRepository studentRepo;

	// get all students

	@GetMapping("/students")
	public List<Student> getAllStudents() {

		List<Student> students = studentRepo.findAll();
		return students;
	}

	// get student by id

	@GetMapping("/student/{id}")
	public Student getStudentById(@PathVariable int id) {
		Student student = studentRepo.findById(id).get();
		return student;
	}

	
	// create new student
	
	@PostMapping("/student/add")
	@ResponseStatus(code= HttpStatus.CREATED)
	public void createStudent(@RequestBody Student student) {
		studentRepo.save(student);
	}
	
	// update student
	
	@PutMapping("/student/update/{id}")
	public Student updateStudent(@PathVariable int id, @RequestBody Student studentData) {
	    Student student = studentRepo.findById(id).get();

	    student.setName(studentData.getName());
	    student.setPercentage(studentData.getPercentage());
	    student.setBranch(studentData.getBranch());

	    return studentRepo.save(student);
	}
	
	
	// Delete student
	
	
	@DeleteMapping("/student/delete/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable int id) {
	    if (studentRepo.existsById(id)) {
	        studentRepo.deleteById(id);
	        return ResponseEntity.ok("Student with ID " + id + " has been deleted.");
	    } else {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found.");
	    }
	}



	
	


	
	
}
