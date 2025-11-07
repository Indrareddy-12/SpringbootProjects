package com.exam.MappingProject.Service;

import com.exam.MappingProject.Dto.DepartmentRequestDto;
import com.exam.MappingProject.Dto.DepartmentResponseDto;
import com.exam.MappingProject.Entity.Department;
import com.exam.MappingProject.Mapping.DepartmentMapper;
import com.exam.MappingProject.Repository.DepartmentRepository;
import com.exam.MappingProject.Repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor

public class DepartmentService {
@Autowired
    private DepartmentRepository deptRepo;
@Autowired
    private EmployeeRepository empRepo;
@Autowired
    private DepartmentMapper mapper;

    public DepartmentResponseDto addDepartment(DepartmentRequestDto dto){

       return mapper.toDto(deptRepo.save( mapper.toEntity(dto)));

    }

    public List<Department> getAllDepts(){

       return  deptRepo.findAll();

    }

}
