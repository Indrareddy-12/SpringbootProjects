package com.exam.MappingProject.Service;

import com.exam.MappingProject.Dto.EmployeeRequestDto;
import com.exam.MappingProject.Dto.EmployeeResponseDto;
import com.exam.MappingProject.Entity.Employees;
import com.exam.MappingProject.Mapping.EmployeeMapping;
import com.exam.MappingProject.Repository.DepartmentRepository;
import com.exam.MappingProject.Repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service


public class EmployeeService {
    @Autowired
    private EmployeeMapping mapper;
    @Autowired
    private DepartmentRepository deptERpo;
    @Autowired
    private EmployeeRepository empRepo;

    public EmployeeResponseDto addEmployee(EmployeeRequestDto dto){

       return  mapper.toDto(empRepo.save(mapper.toEntity(dto)));

    }
    public List<Employees> getAllEmployees(){

        return  empRepo.findAll();


    }


}
