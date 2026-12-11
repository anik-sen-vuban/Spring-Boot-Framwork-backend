package com.anik.JPARelationshipsDemoApplication.service;

import org.springframework.stereotype.Service;

import com.anik.JPARelationshipsDemoApplication.model.Student;
import com.anik.JPARelationshipsDemoApplication.model.StudentProfile;
import com.anik.JPARelationshipsDemoApplication.repository.StudentProfileRepository;
import com.anik.JPARelationshipsDemoApplication.repository.StudentRepository;

@Service 
public class StudentProfileService {

    private final StudentRepository studentRepository;
    private final StudentProfileRepository studentProfileRepository;

    public StudentProfileService(
        StudentRepository studentRepository,
        StudentProfileRepository studentProfileRepository
    ){
        this.studentProfileRepository = studentProfileRepository;
        this.studentRepository = studentRepository;
    }

    public StudentProfile createProfile(Long student_id, StudentProfile profile){
        Student student = studentRepository.findById(student_id)
            .orElseThrow(() -> 
            new RuntimeException("Student not found")
        );

        profile.setStudent(student);

        return studentProfileRepository.save(profile);
    }
}
