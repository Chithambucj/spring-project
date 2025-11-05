package com.example.bddregression.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bddregression.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
