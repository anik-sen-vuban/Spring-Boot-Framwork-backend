package com.anik.JPARelationshipsDemoApplication.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@Entity
@Table (name = "student_profiles")
public class StudentProfile {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String bio;
    private String phone;

    //Relationship with Student entity
    @OneToOne
    // @JoinColumn(name = "student_id", unique = true)
    private Student student;


    public StudentProfile(){

    }
}
