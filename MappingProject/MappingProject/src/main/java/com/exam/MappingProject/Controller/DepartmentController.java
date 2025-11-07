package com.exam.MappingProject.Controller;

import com.exam.MappingProject.Dto.DepartmentRequestDto;
import com.exam.MappingProject.Dto.DepartmentResponseDto;
import com.exam.MappingProject.Entity.Department;
import com.exam.MappingProject.Service.DepartmentService;
import jakarta.validation.constraints.NegativeOrZero;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController


@RequestMapping("/api/department")
public class DepartmentController {
   @Autowired
    private DepartmentService service;

    @PostMapping("/add")
    public ResponseEntity<DepartmentResponseDto>  addDepartment(@RequestBody DepartmentRequestDto dto){
        return ResponseEntity.ok(service.addDepartment(dto));

    }
    @GetMapping
    public List<Department> getAllDepts(){

        return service.getAllDepts();
    }

}
