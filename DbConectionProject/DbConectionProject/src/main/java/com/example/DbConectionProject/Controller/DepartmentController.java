package com.example.DbConectionProject.Controller;


import com.example.DbConectionProject.Entity.Department.Department;

import com.example.DbConectionProject.Entity.Employee.Employee;
import com.example.DbConectionProject.Service.InsertionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {

    private InsertionService service;

    @PostMapping("/dept")
    public ResponseEntity<Department> addDepartment(@RequestBody Department dept){

        return ResponseEntity.ok().body( service.addDepartment(dept));

    }

    @PostMapping("/emp")
    public ResponseEntity<Employee> addEmp(@RequestBody Employee emp){
        return new ResponseEntity<>(service.addEmployee(emp), HttpStatus.OK);
    }

    public DepartmentController(InsertionService service) {
        this.service = service;
    }
}
