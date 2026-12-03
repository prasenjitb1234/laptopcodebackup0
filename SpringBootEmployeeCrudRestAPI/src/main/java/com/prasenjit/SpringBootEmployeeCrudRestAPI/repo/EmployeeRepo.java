package com.prasenjit.SpringBootEmployeeCrudRestAPI.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prasenjit.SpringBootEmployeeCrudRestAPI.entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

}
