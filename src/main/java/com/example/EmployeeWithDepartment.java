package com.example;

public class EmployeeWithDepartment {

    private int id;
    private String name;
    private Double salary;
    private String dept;

    public EmployeeWithDepartment(int id, String name, Double salary, String dept) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.dept = dept;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getSalary() {
        return salary;
    }

    public String getDept() {
        return dept;
    }
}
