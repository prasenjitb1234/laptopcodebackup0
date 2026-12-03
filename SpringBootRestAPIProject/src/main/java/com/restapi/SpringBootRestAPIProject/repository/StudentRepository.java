package com.restapi.SpringBootRestAPIProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restapi.SpringBootRestAPIProject.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer>{

	
	
	
	
}
