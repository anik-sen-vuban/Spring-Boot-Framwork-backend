package com.anik.JPARelationshipsDemoApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anik.JPARelationshipsDemoApplication.model.UserPassport;

public interface UserPassportRepository extends JpaRepository<UserPassport, Long>{
    
}
