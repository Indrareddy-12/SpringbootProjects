package com.exam.MappingProject.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class DepartmentResponseDto {
    private Integer deptId;
    private String deptName;
    private List<EmployeeResponseDto> employeeResponseDtoList;

}
