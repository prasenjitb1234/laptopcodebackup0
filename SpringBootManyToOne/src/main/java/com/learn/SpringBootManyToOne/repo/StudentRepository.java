package com.learn.SpringBootManyToOne.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.SpringBootManyToOne.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{

}
