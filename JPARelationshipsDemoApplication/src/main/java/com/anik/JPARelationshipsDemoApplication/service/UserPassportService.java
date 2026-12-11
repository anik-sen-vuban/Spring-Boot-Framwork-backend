package com.anik.JPARelationshipsDemoApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.anik.JPARelationshipsDemoApplication.model.User;
import com.anik.JPARelationshipsDemoApplication.model.UserPassport;
import com.anik.JPARelationshipsDemoApplication.repository.UserPassportRepository;
import com.anik.JPARelationshipsDemoApplication.repository.UserRepository;

@Service
public class UserPassportService {
    private final UserRepository userRepository;
    private final UserPassportRepository userPassportRepository;

    public UserPassportService(
        UserRepository userRepository,
        UserPassportRepository userPassportRepository
    ){
        this.userRepository = userRepository;
        this.userPassportRepository = userPassportRepository;
    }

    public UserPassport createUserPassport(Long user_id, UserPassport reqUserPassport){
        User user = userRepository.findById(user_id)
            .orElseThrow(() ->
            new RuntimeException("User not found")
        );

        reqUserPassport.setUser(user);
        return userPassportRepository.save(reqUserPassport);
    }

    public Optional<UserPassport> getAUserPassport(Long userId){
        User user = userRepository
            .findById(userId)
            .orElseThrow(() ->
            new RuntimeException("User Not found")
        );

        return userPassportRepository.findById(userId);
    }
}
