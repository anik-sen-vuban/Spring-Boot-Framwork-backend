package com.anik.JPARelationshipsDemoApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anik.JPARelationshipsDemoApplication.model.StudentProfile;

public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long>{
    
}
