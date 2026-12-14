package com.anik.JPARelationshipsDemoApplication.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anik.JPARelationshipsDemoApplication.model.StudentMtoM;
import com.anik.JPARelationshipsDemoApplication.service.StudentMtoMService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping ("/api")
public class StudentMtoMController {
    private final StudentMtoMService studentMtoMService;

    public StudentMtoMController(
        StudentMtoMService studentMtoMService
    ){
        this.studentMtoMService = studentMtoMService;
    }

    @PostMapping("/studentms")
    public ResponseEntity<StudentMtoM> createStudent(
        @RequestBody StudentMtoM studentMtoM
    ){
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(studentMtoMService.createStudent(studentMtoM));
    }

    @GetMapping("/studentms")
    public ResponseEntity <List<StudentMtoM>> getAllStudent(){
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(studentMtoMService.getAllStu());
    }
    
    @GetMapping("/studentms/{stuId}")
    public ResponseEntity <StudentMtoM> getAStudent(@PathVariable Long stuId){
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(studentMtoMService.getStuById(stuId));
    }

    @PutMapping("/studentms/{stuId}/courses/{courseId}")
    public ResponseEntity<StudentMtoM> assignCourse(
        @PathVariable Long stuId,
        @PathVariable Long courseId
    ){
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(studentMtoMService.assignCourse(stuId, courseId));
    }

    @DeleteMapping("/studentms/{stuId}/courses/{courseId}")
    public ResponseEntity<String> deleteCourse(
        @PathVariable Long stuId,
        @PathVariable Long courseId
    ){
        studentMtoMService.removeCourse(stuId, courseId);
        return ResponseEntity
            .status(HttpStatus.OK)
            .body("Course Deleted Done");
    }

}
