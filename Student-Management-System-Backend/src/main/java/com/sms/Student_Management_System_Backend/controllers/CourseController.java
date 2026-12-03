package com.sms.Student_Management_System_Backend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sms.Student_Management_System_Backend.entities.Course;
import com.sms.Student_Management_System_Backend.services.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
	
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/all")
	public List<Course> getAllCourses(){
		return courseService.getAllCourses();
	}
	
	@PostMapping("/create")
	public ResponseEntity<Course> createCourse(@RequestBody Course course) {
	    Course createdCourse = courseService.createCourse(course);
	    return ResponseEntity.ok(createdCourse);
	}
	
	@GetMapping("/{id}")
	public Course getCourseById(@PathVariable int id) {
		return courseService.getCourseById(id);
	}
	
	@PutMapping("/update/{id}")
	public Course updateCourse(@PathVariable int id, @RequestBody Course course) {
		return courseService.updateCourse(id, course);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteCourse(@PathVariable int id) {
	    courseService.deleteCourse(id);
	    return ResponseEntity.ok("Course with ID " + id + " deleted successfully.");
	}

	
}
