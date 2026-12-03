package com.sms.Student_Management_System_Backend.services;

import java.util.List;

import com.sms.Student_Management_System_Backend.entities.Course;

public interface CourseService {
	
	public List<Course> getAllCourses();
	
	public Course createCourse(Course course);
	
	Course getCourseById(int id);
	
	Course updateCourse(int id, Course course);
	
	void deleteCourse(int id);

	
}
