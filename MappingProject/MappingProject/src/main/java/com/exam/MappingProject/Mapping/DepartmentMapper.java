package com.exam.MappingProject.Mapping;

import com.exam.MappingProject.Dto.DepartmentRequestDto;
import com.exam.MappingProject.Dto.DepartmentResponseDto;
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

@NoArgsConstructor
@AllArgsConstructor
@Component
public class DepartmentMapper {
@Autowired
    private ObjectMapper objectMapper;
@Autowired
    private DepartmentRepository deptRepo;
@Autowired
    private EmployeeRepository empRepo;

    public Department toEntity(DepartmentRequestDto dto){

        return objectMapper.convertValue(dto,Department.class);
    }

    public DepartmentResponseDto toDto(Department department){

        DepartmentResponseDto dto=objectMapper.convertValue(department,DepartmentResponseDto.class);

        List<Employees> emps=empRepo.findAll();

        List<EmployeeResponseDto> employeeResponseDtoList=new ArrayList<>();

        for(Employees e:emps){
            EmployeeResponseDto emp=objectMapper.convertValue(e,EmployeeResponseDto.class);
            employeeResponseDtoList.add(emp);
        }
        dto.setEmployeeResponseDtoList(employeeResponseDtoList);

        return dto;
    }

}
