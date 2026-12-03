package com.angularconnect.AngularWithSpringBoot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.angularconnect.AngularWithSpringBoot.entity.User;
import com.angularconnect.AngularWithSpringBoot.repo.UserRepo;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {
	
	@Autowired
	private UserRepo userRepo;
	
	@GetMapping("/users")
	public List<User> getAllUsers(){
		return userRepo.findAll();
	}
	
//	@PostMapping("/save")
//	public User createUser(@RequestBody User user) {
//		return userRepo.save(user);
//	}
	
	
	
	
	
	
}
