package com.anik.JPARelationshipsDemoApplication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.anik.JPARelationshipsDemoApplication.model.Department;
import com.anik.JPARelationshipsDemoApplication.model.Employee;
import com.anik.JPARelationshipsDemoApplication.repository.DepartmentRepository;
import com.anik.JPARelationshipsDemoApplication.repository.EmployeeRepository;

@Service
public class EmployeeService {
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public EmployeeService(
        DepartmentRepository departmentRepository,
        EmployeeRepository employeeRepository
    ){
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(Long deptId, Employee reqEmployee){
        Department dept = departmentRepository.findById(deptId)
            .orElseThrow(
                () -> new RuntimeException("Department not found")
            );

        reqEmployee.setDepartment(dept);
        return employeeRepository.save(reqEmployee);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeeByDepartment(
        Long deptId
    ){
        return employeeRepository.findByDepartmentId(deptId);
    }
}
