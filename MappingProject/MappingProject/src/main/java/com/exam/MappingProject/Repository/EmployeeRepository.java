package com.exam.MappingProject.Repository;

import com.exam.MappingProject.Entity.Employees;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employees,Integer> {
}
