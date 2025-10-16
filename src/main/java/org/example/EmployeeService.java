package org.example;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    List<Employee> employees = new ArrayList<>();
    int i=1;
    public EmployeeService(){
        this.employees.add(new Employee(i++, "James Gun", "DC", 45));
        this.employees.add(new Employee(i++, "Peter Parker", "Marvel", 28));
        this.employees.add(new Employee(i++, "Bruce Wayne", "DC", 40));
        this.employees.add(new Employee(i++, "Tony Stark", "Marvel", 48));
        this.employees.add(new Employee(i++, "Clark Kent", "DC", 35));
        this.employees.add(new Employee(i++, "Natasha Romanoff", "Marvel", 33));
        this.employees.add(new Employee(i++, "Diana Prince", "DC", 32));
        this.employees.add(new Employee(i++, "Steve Rogers", "Marvel", 39));
        this.employees.add(new Employee(i++, "Barry Allen", "DC", 29));
        this.employees.add(new Employee(i++, "Wanda Maximoff", "Marvel", 30));
    }

    public List<Employee> getAllEmployees(){
        return employees;
    }

    public Employee addEmployee(Employee employee){
        employee.setId(i++);
        employees.add(employee);
        return employee;
    }
}
