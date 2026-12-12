package com.anik.JPARelationshipsDemoApplication.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anik.JPARelationshipsDemoApplication.model.Department;
import com.anik.JPARelationshipsDemoApplication.service.DepartmentService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(
        DepartmentService departmentService
    ){
        this.departmentService = departmentService;
    }

    @PostMapping("/departments")
    public ResponseEntity<Department> createDept(
        @RequestBody Department reqDepartment
    ) {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(departmentService.createDepartment(reqDepartment));
    }

    @GetMapping("/departments")
    public ResponseEntity<List<Department>> getAllDept() {
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(departmentService.getAllDept());
    }
    
}
