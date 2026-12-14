package com.anik.JPARelationshipsDemoApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anik.JPARelationshipsDemoApplication.model.StudentMtoM;

public interface StudentMtoMRepository extends JpaRepository<StudentMtoM, Long>{
    
}
