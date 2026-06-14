package com.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class JavaComparableAndComparatorExample {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(101, "Balaji", 50000.0),
                new Employee(103, "Arun", 70000.0),
                new Employee(102, "Kiran", 60000.0)
        );

        Collections.sort(employees);

        employees.forEach(System.out::println);
        Collections.sort(employees,new SalaryComparator());

        employees.forEach(System.out::println);
    }
}
