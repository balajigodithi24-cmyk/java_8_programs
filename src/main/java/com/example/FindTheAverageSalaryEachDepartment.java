package com.example;

import java.util.*;
import java.util.stream.Collectors;

public class FindTheAverageSalaryEachDepartment {

public static void main(String[] args) {


    EmployeeWithDepartment e1 = new EmployeeWithDepartment(101, "Balaji", 50000.0, "IT");
    EmployeeWithDepartment e2 = new EmployeeWithDepartment(101, "Anu", 50000.0, "IT");
    EmployeeWithDepartment e3 = new EmployeeWithDepartment(102, "Arun", 60000.0, "HR");
    EmployeeWithDepartment e4 = new EmployeeWithDepartment(101, "Ram", 80000.0, "IT");
    EmployeeWithDepartment e5 = new EmployeeWithDepartment(101, "Siva", 60000.0, "IT");
    EmployeeWithDepartment e6 = new EmployeeWithDepartment(102, "Sai", 60000.0, "HR");



    List<EmployeeWithDepartment> employeeWithDepartment = new ArrayList<>();
        employeeWithDepartment.add(e1);
        employeeWithDepartment.add(e2);
        employeeWithDepartment.add(e3);
    employeeWithDepartment.add(e4);
    employeeWithDepartment.add(e5);
    employeeWithDepartment.add(e6);
    Map<String, Double> result =employeeWithDepartment.stream()
            .collect(Collectors.groupingBy(EmployeeWithDepartment::getDept, Collectors.averagingDouble(EmployeeWithDepartment::getSalary)));
    System.out.println(result);


    Map<String, Optional<EmployeeWithDepartment>> highestSalaryByDept =
            employeeWithDepartment.stream()
                    .collect(Collectors.groupingBy(
                            EmployeeWithDepartment::getDept,
                            Collectors.maxBy(
                                    Comparator.comparing(EmployeeWithDepartment::getSalary)
                            )
                    ));

    highestSalaryByDept.forEach((dept, emp) ->
            System.out.println(dept + " -> " + emp.get().getSalary()));

}
}
