package com.anik.JPARelationshipsDemoApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anik.JPARelationshipsDemoApplication.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    
}
