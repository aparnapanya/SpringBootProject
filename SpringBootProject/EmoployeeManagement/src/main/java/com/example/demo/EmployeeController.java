package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/create")
    public Employee createEmployee(@RequestParam String name,
                                   @RequestParam int age,
                                   @RequestParam char designation) {
        return service.createEmployee(name, age, designation);
    }

    @GetMapping("/all")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    @PutMapping("/raise")
    public String raiseSalary(@RequestParam String name, @RequestParam int percentage) {
        return service.raiseSalary(name, percentage)
                ? "Salary updated successfully!"
                : "Employee not found!";
    }
}
