package com.learn.SpringRestCRUDTry.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.SpringRestCRUDTry.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer>{

	
	
	
	
}
