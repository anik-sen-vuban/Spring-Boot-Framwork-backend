package com.anik.JPARelationshipsDemoApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.anik.JPARelationshipsDemoApplication.model.Department;
import com.anik.JPARelationshipsDemoApplication.repository.DepartmentRepository;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentService(
        DepartmentRepository departmentRepository
    ){
        this.departmentRepository = departmentRepository;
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

    public void deleteDept(Long id){
        Department dept = departmentRepository.findById(id)
            .orElseThrow(
                () -> new RuntimeException("Department not found")
            );

        departmentRepository.delete(dept);
    }
}