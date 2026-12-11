package com.anik.JPARelationshipsDemoApplication.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anik.JPARelationshipsDemoApplication.model.Student;
import com.anik.JPARelationshipsDemoApplication.model.StudentProfile;
import com.anik.JPARelationshipsDemoApplication.service.StudentProfileService;
import com.anik.JPARelationshipsDemoApplication.service.StudentService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequestMapping ("/api")
public class StudentController {

    private final StudentService studentService;
    private final StudentProfileService studentProfileService;

    public StudentController(
        StudentService studentService,
        StudentProfileService studentProfileService
    ){
        this.studentService = studentService;
        this.studentProfileService = studentProfileService;
    }


    @PostMapping("/students")
    public ResponseEntity<Student> createStudent(@RequestBody Student reqStudent) {
        //TODO: process POST request

        return ResponseEntity
            .created(null)
            .body(studentService.createStudent(reqStudent));
    }

    @PostMapping("/students/{studentId}/profile")
    public ResponseEntity<StudentProfile> createProfile(
        @PathVariable Long studentId,
        @RequestBody StudentProfile reqProfile
    ) {
        //TODO: process POST request
        return ResponseEntity
            .created(null)
            .body(studentProfileService.createProfile(studentId, reqProfile));
    }
    
}
