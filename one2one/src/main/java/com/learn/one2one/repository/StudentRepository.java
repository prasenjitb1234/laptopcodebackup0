package com.learn.one2one.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.one2one.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer>{

}
