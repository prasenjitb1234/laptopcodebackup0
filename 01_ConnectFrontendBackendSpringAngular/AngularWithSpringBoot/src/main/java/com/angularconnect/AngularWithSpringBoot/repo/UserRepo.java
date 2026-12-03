package com.angularconnect.AngularWithSpringBoot.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.angularconnect.AngularWithSpringBoot.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User,Integer>{

}
