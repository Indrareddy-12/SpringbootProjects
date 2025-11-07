package com.example.DbConectionProject.Service;

import com.example.DbConectionProject.Entity.Department.Department;
import com.example.DbConectionProject.Entity.Employee.Employee;
import com.example.DbConectionProject.Repository.DepartmentRepo.DepartmentRepository;
import com.example.DbConectionProject.Repository.EmployeeRepo.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InsertionService {

    private DepartmentRepository  deptRepo;
   private EmployeeRepository empRepo;

   @Transactional("mysqlTransactionManager")
    public Department addDepartment(Department department){
        return deptRepo.save(department);

    }
    @Transactional("oracleTransactionManager")
public Employee addEmployee (Employee emp){
    return empRepo.save(emp);
    }
//    public List<Department> getDepts(){
//        return deptRepo.findAll();
//    }

    public InsertionService(DepartmentRepository deptRepo, EmployeeRepository empRepo) {
        this.deptRepo = deptRepo;
        this.empRepo = empRepo;
    }
}
