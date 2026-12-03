package com.sms.Student_Management_System_Backend.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sms.Student_Management_System_Backend.entities.Student;
import com.sms.Student_Management_System_Backend.exceptions.ResourseNotFoundException;
import com.sms.Student_Management_System_Backend.repositories.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public List<Student> getAllStudents() {

		return studentRepository.findAll();
	}

	@Override
	public Student createStudent(Student student) {

		return studentRepository.save(student);
	}

	@Override
	public Student getStudentById(int id) {

		return studentRepository.findById(id)
				.orElseThrow(() -> new ResourseNotFoundException("Student not found with id : " + id));
	}

	@Override
	public Student updateStudent(int id, Student updatedStudent) {

		Student student = getStudentById(id);

		student.setFirstName(updatedStudent.getFirstName());
		student.setLastName(updatedStudent.getLastName());
		student.setCity(updatedStudent.getCity());
		student.setCourses(updatedStudent.getCourses());
		student.setEmail(updatedStudent.getEmail());
		student.setDepartment(updatedStudent.getDepartment());
		student.setGender(updatedStudent.getGender());
		student.setPhone(updatedStudent.getPhone());
		student.setPrnNo(updatedStudent.getPrnNo());

		return studentRepository.save(student);
	}

	@Override
	public void deleteStudent(int id) {

		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new ResourseNotFoundException("Cannot Delete. Student not found with id : " + id));
		studentRepository.delete(student);
	}

}
