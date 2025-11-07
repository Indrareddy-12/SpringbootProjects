package com.example.DbConectionProject.Repository.DepartmentRepo;

import com.example.DbConectionProject.Entity.Department.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Integer> {
}
