package com.anik.JPARelationshipsDemoApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anik.JPARelationshipsDemoApplication.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{
    
}
