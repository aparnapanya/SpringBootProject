package com.example.demo;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public Employee createEmployee(String name, int age, char designation) {
        double salary = 0;
        switch (Character.toUpperCase(designation)) {
            case 'P': salary = 20000; break;
            case 'M': salary = 25000; break;
            case 'T': salary = 15000; break;
            default: throw new RuntimeException("Invalid Designation");
        }
        Employee employee = new Employee(name, age, designation, salary);
        return repository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public boolean raiseSalary(String name, int percentage) {
        return repository.findByName(name).map(employee -> {
            double updatedSalary = employee.getSalary() + (employee.getSalary() * percentage / 100);
            employee.setSalary(updatedSalary);
            repository.save(employee);
            return true;
        }).orElse(false);
    }
}

