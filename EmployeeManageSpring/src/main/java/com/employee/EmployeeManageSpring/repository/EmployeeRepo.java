package com.employee.EmployeeManageSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee.EmployeeManageSpring.entities.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Integer>{

}
