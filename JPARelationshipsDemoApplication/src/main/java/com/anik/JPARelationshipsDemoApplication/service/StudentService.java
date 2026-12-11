package com.anik.JPARelationshipsDemoApplication.service;

import org.springframework.stereotype.Service;

import com.anik.JPARelationshipsDemoApplication.model.Student;
import com.anik.JPARelationshipsDemoApplication.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(
        StudentRepository studentRepository
    ){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student){
        return studentRepository.save(student);
    }
}
