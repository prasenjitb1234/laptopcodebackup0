package com.sms.Student_Management_System_Backend.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sms.Student_Management_System_Backend.entities.Course;
import com.sms.Student_Management_System_Backend.entities.Department;
import com.sms.Student_Management_System_Backend.exceptions.ResourseNotFoundException;
import com.sms.Student_Management_System_Backend.repositories.CourseRepository;
import com.sms.Student_Management_System_Backend.repositories.DepartmentRepository;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	private CourseRepository courseRepository;
	
	@Autowired
	private DepartmentRepository departmentRepository;

	@Override
	public List<Course> getAllCourses() {

		return courseRepository.findAll();
	}

	@Override
	public Course createCourse(Course course) {
	    int deptId = course.getDepartment().getDeptId();
	    Department fullDept = departmentRepository.findById(deptId)
	        .orElseThrow(() -> new ResourseNotFoundException("Department not found with id: " + deptId));
	    
	    course.setDepartment(fullDept); // set full dept
	    
	    return courseRepository.save(course);
	}


	@Override
	public Course getCourseById(int id) {

		return courseRepository.findById(id)
				.orElseThrow(() -> new ResourseNotFoundException("course Not found with id : " + id));
	}

	@Override
	public Course updateCourse(int id, Course updatedCourse) {
	    Course course = getCourseById(id);

	    course.setCourseName(updatedCourse.getCourseName());
	    course.setCourseCode(updatedCourse.getCourseCode());
	    course.setCourseDescription(updatedCourse.getCourseDescription());

	    //  Correct : Load full Department before setting it
	    int deptId = updatedCourse.getDepartment().getDeptId();
	    Department fullDept = departmentRepository.findById(deptId)
	        .orElseThrow(() -> new ResourseNotFoundException("Department not found with id: " + deptId));
	    course.setDepartment(fullDept);

	    course.setStudents(updatedCourse.getStudents());

	    return courseRepository.save(course);
	}

	
	
	@Override
	public void deleteCourse(int id) {
	    Course course = courseRepository.findById(id)
	        .orElseThrow(() -> new ResourseNotFoundException("Cannot delete. Course not found with id: " + id));

	    // Remove this course from each student's course list
	    course.getStudents().forEach(student -> student.getCourses().remove(course));
	    
	    courseRepository.delete(course);
	}



}
