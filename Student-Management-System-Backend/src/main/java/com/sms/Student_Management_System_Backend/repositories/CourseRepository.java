package com.sms.Student_Management_System_Backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sms.Student_Management_System_Backend.entities.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer>{

}
