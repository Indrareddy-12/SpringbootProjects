package com.exam.MappingProject.Mapping;

import com.exam.MappingProject.Dto.DepartmentRequestDto;
import com.exam.MappingProject.Dto.EmployeeRequestDto;
import com.exam.MappingProject.Dto.EmployeeResponseDto;
import com.exam.MappingProject.Entity.Department;
import com.exam.MappingProject.Entity.Employees;
import com.exam.MappingProject.Repository.DepartmentRepository;
import com.exam.MappingProject.Repository.EmployeeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeMapping {
      @Autowired
    private DepartmentRepository deptRepo;
        @Autowired
    private EmployeeRepository empRepo;
        @Autowired
    private ObjectMapper objectMapper;

    public Employees toEntity(EmployeeRequestDto dto) {

        Employees emp= objectMapper.convertValue(dto, Employees.class);

        if(dto.getDeptId()!=null){

            Department dept=deptRepo.findById(dto.getDeptId()).orElseThrow(()->
                    new RuntimeException("Dept Not Found"));
            emp.setDepartment(dept);


        }
        return emp;

    }

    public EmployeeResponseDto toDto(Employees employees) {

        EmployeeResponseDto dto = objectMapper.convertValue(employees, EmployeeResponseDto.class);

        if (employees.getDepartment()!= null) {

            dto.setDeptId(employees.getDepartment().getDeptId());
        }

        return dto;
    }
}
