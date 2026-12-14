package com.anik.JPARelationshipsDemoApplication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.anik.JPARelationshipsDemoApplication.model.Course;
import com.anik.JPARelationshipsDemoApplication.model.StudentMtoM;
import com.anik.JPARelationshipsDemoApplication.repository.CourseRepository;
import com.anik.JPARelationshipsDemoApplication.repository.StudentMtoMRepository;

@Service
public class StudentMtoMService {
    private final StudentMtoMRepository studentMtoMRepository;
    private final CourseRepository courseRepository;

    public StudentMtoMService(
            StudentMtoMRepository studentMtoMRepository,
            CourseRepository courseRepository) {
        this.studentMtoMRepository = studentMtoMRepository;
        this.courseRepository = courseRepository;
    }

    public StudentMtoM createStudent(StudentMtoM reqStu) {
        return studentMtoMRepository.save(reqStu);
    }

    public List<StudentMtoM> getAllStu() {
        return studentMtoMRepository.findAll();
    }

    public StudentMtoM getStuById(Long stuId) {
        StudentMtoM stu = studentMtoMRepository.findById(stuId)
                .orElseThrow(
                        () -> new RuntimeException("Student not found"));
        return stu;
    }

    public StudentMtoM assignCourse(Long stuId, Long courseId) {
        StudentMtoM stu = studentMtoMRepository.findById(stuId)
                .orElseThrow(
                        () -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(
                        () -> new RuntimeException("Course not found")

                );
        // stu.getCourses().add(course);
        if (!stu.getCourses().contains(course)) {
            stu.getCourses().add(course);
        }

        return studentMtoMRepository.save(stu);
    }

    public StudentMtoM removeCourse(Long stuId, Long courseId) {
        StudentMtoM stu = studentMtoMRepository.findById(stuId)
                .orElseThrow(
                        () -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(
                        () -> new RuntimeException("Course not found")

                );

        if (stu.getCourses().contains(course)) {
            stu.getCourses().remove(course);
        }

        return studentMtoMRepository.save(stu);
    }

}
