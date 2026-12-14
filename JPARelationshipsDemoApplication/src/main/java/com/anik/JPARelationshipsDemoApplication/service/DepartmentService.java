package com.anik.JPARelationshipsDemoApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.anik.JPARelationshipsDemoApplication.model.Department;
import com.anik.JPARelationshipsDemoApplication.model.Employee;
import com.anik.JPARelationshipsDemoApplication.repository.DepartmentRepository;
import com.anik.JPARelationshipsDemoApplication.repository.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DepartmentService(
        DepartmentRepository departmentRepository,
        EmployeeRepository employeeRepository
    ){
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    public Department createDepartment(Department reqDepartment){
        return departmentRepository.save(reqDepartment);
    }

    public List<Department> getAllDept(){
        return departmentRepository.findAll();
    }

    public Department getADept(Long id){
        return departmentRepository.findById(id)
            .orElseThrow(
                () -> new RuntimeException("Department not found")
            );
    }


    @Transactional
    public void deleteDept(Long id){
        Department dept = departmentRepository.findById(id)
            .orElseThrow(
                () -> new RuntimeException("Department not found")
            );

        List<Employee> emps = employeeRepository.findByDepartmentId(id);
        employeeRepository.deleteAll(emps);

        departmentRepository.delete(dept);
    }
}