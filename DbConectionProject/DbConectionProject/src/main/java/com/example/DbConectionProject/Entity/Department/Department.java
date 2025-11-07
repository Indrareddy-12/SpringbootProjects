package com.example.DbConectionProject.Entity.Department;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "A_Dept_Table")
public class Department {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
 

    private String deptName;










    public void setId(int id) {
        this.id = id;
    }

    public String getDeptname() {
        return deptName;
    }

    public void setDeptname(String deptName) {
        this.deptName = deptName;
    }

    public Department() {
    }

    public Department(int id, String deptName) {
        this.id = id;
        this.deptName = deptName;
    }
}
