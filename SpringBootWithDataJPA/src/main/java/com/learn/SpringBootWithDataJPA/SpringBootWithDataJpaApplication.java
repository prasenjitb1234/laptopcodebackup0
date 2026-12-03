package com.learn.SpringBootWithDataJPA;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

import com.learn.SpringBootWithDataJPA.entities.Student;
import com.learn.SpringBootWithDataJPA.service.StudentService;
import com.learn.SpringBootWithDataJPA.service.StudentServiceImpl;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootWithDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(SpringBootWithDataJpaApplication.class, args);
		StudentService stdService = context.getBean(StudentServiceImpl.class);
		
		Student std = new Student();
		std.setName("prasenjit");
		std.setRollno(101);
		std.setMarks(93.5f);
		boolean status = stdService.addStudentDetails(std);
		
		if(status) {
			System.out.println("student inserted successfully");
		}
		else {
			System.out.println("student not inserted ");
		}
		
		
	}

}
