package com.anik.JPARelationshipsDemoApplication.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anik.JPARelationshipsDemoApplication.model.Employee;
import com.anik.JPARelationshipsDemoApplication.service.EmployeeService;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api")
public class EmployeeController {
    private final EmployeeService employeeService;
    
    public EmployeeController(
        EmployeeService employeeService
    ){
        this.employeeService = employeeService;
    }

    @PostMapping("/employees/{deptId}")
    public ResponseEntity<Employee> createEmp(
        @PathVariable Long deptId,
        @RequestBody Employee reqEmp
    ){
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(employeeService.createEmployee(deptId, reqEmp));
    }

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmps(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/departments/{deptId}/employees")
    public ResponseEntity<List<Employee>> getEmpByDept(
        @PathVariable Long deptId
    ) {
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(employeeService.getEmployeeByDepartment(deptId));
    }
    
}
