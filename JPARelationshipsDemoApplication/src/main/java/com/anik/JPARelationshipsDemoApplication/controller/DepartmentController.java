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
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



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

    @DeleteMapping("/departments/{deptId}")
    public ResponseEntity<String> deleteDept(
        @PathVariable Long deptId
    ){
        departmentService.deleteDept(deptId);
        return ResponseEntity.ok("Successfully deleted");
    }
    
}
