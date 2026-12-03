package com.learn.SpringRestCRUDTry.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.SpringRestCRUDTry.entities.Student;
import com.learn.SpringRestCRUDTry.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepo;

	@Override
	public List<Student> getAllStudents() {

		return studentRepo.findAll();
	}

	@Override
	public Student createStudent(Student student) {
		// TODO Auto-generated method stub
		return studentRepo.save(student);
	}

	@Override
	public Student getStudentById(int id) {

		return studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
	}

	@Override
	public Student updateStudent(int id, Student updatedStudent) {

		Student student = getStudentById(id);

		student.setName(updatedStudent.getName());
		student.setBranch(updatedStudent.getBranch());
		student.setPercentage(updatedStudent.getPercentage());

		return studentRepo.save(student);

	}

	@Override
	public void deleteStudent(int id) {
		studentRepo.deleteById(id);
		
	}

}
