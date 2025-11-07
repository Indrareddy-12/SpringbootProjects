package com.example.DbConectionProject.Repository.EmployeeRepo;

import com.example.DbConectionProject.Entity.Employee.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
}
