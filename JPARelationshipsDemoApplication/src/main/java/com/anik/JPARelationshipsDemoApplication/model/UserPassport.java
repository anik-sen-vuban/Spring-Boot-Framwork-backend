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
@Table (name = "user_passports")
public class UserPassport {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String passportNumber;
    private String country;

    @OneToOne
    @JoinColumn (name = "user_id", unique = true)
    private User user;

    public UserPassport(){

    }
    
}
