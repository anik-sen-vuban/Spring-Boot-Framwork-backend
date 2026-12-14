package com.anik.JPARelationshipsDemoApplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anik.JPARelationshipsDemoApplication.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    List<Employee> findByDepartmentId(Long deptId);
}
