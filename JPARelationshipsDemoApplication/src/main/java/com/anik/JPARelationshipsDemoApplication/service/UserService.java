package com.anik.JPARelationshipsDemoApplication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.anik.JPARelationshipsDemoApplication.model.User;
import com.anik.JPARelationshipsDemoApplication.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(
        UserRepository userRepository
    ){
        this.userRepository = userRepository;
    }

    public User createUser(User requser){
        return userRepository.save(requser);
    }

    public List<User> getAllUser(){
        return userRepository.findAll();
    }
}
