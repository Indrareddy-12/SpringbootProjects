package com.exam.MappingProject.Controller;

import com.exam.MappingProject.Dto.EmployeeRequestDto;
import com.exam.MappingProject.Dto.EmployeeResponseDto;
import com.exam.MappingProject.Entity.Employees;
import com.exam.MappingProject.Service.EmployeeService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@NoArgsConstructor
@RestController
@RequestMapping("/emp")
public class EmployeeController {
     @Autowired
    private EmployeeService service;

    @PostMapping("/add")
    public ResponseEntity<EmployeeResponseDto>  addEmps(@RequestBody EmployeeRequestDto dto){

      return ResponseEntity.ok(  service.addEmployee(dto));

    }
    @GetMapping
    public ResponseEntity<List<Employees>> getAllEmps(){

        return  ResponseEntity.ok(service.getAllEmployees());
    }
}
