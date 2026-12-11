package com.anik.JPARelationshipsDemoApplication.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anik.JPARelationshipsDemoApplication.model.User;
import com.anik.JPARelationshipsDemoApplication.model.UserPassport;
import com.anik.JPARelationshipsDemoApplication.service.UserPassportService;
import com.anik.JPARelationshipsDemoApplication.service.UserService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;
    private final UserPassportService userPassportService;

    public UserController(
        UserService userService,
        UserPassportService userPassportService
    ){
        this.userService = userService;
        this.userPassportService = userPassportService;
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody User reqUser) {
        
        return ResponseEntity
            .created(null)
            .body(userService.createUser(reqUser));
    }
    
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUser(){
        return ResponseEntity
            .ok(userService.getAllUser());
    }
    
    @PostMapping("/users/{userId}/passport")
    public ResponseEntity<UserPassport> createUserPassport(
        @PathVariable Long userId,
        @RequestBody UserPassport reqUserPassport
    ) {
        return ResponseEntity
            .created(null)
            .body(userPassportService.createUserPassport(userId, reqUserPassport));
    }

    @GetMapping("/users/{userId}/passport")
    public ResponseEntity<UserPassport> getMethodName(
        @PathVariable Long userId
    ) {
        return ResponseEntity
            .ok(userPassportService.getAUserPassport(userId).get());
    }
    
}
