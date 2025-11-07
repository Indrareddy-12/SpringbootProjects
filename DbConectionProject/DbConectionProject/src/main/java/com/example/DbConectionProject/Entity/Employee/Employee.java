package com.example.DbConectionProject.Entity.Employee;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "A_Emp_Table")
public class Employee {

    @Id
    @SequenceGenerator(name = "e_seq",allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "e-seq")
    private int id;

    private String name;

    private double salary;


    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Employee() {
    }

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}
