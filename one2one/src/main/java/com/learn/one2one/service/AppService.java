package com.learn.one2one.service;

import com.learn.one2one.entities.Address;
import com.learn.one2one.repository.AddressRepository;
import com.learn.one2one.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.one2one.entities.Student;

@Service
public class AppService {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private AddressRepository addressRepository;

	@Transactional
	public void saveData(){
		Address prasenjitAddress = new Address("52,At Post Arale","Satara","Maharashtra");
		Student prasenjit = new Student("Prasenjit",932595358, prasenjitAddress);




		addressRepository.save(prasenjitAddress);
		studentRepository.save(prasenjit);

		System.out.println("Data for student and address tables are now inserted .. ");
		
	}
	
	
	
}
