package com.demo.controller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Employee;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    private Map<Long, Employee> employeeMap = new HashMap<>();
    
    public EmployeeController() {
        employeeMap.put(1L, new Employee(1L, "Alice", "Developer"));
        employeeMap.put(2L, new Employee(2L, "Bob", "Manager"));
        employeeMap.put(3L, new Employee(3L, "Charlie", "Tester"));
    }

    @GetMapping("/getEmployees")
    public Collection<Employee> getEmployees() {
        return employeeMap.values();
    }

    @PostMapping("/addEmployee")
    public Employee addEmployee(@RequestBody Employee employee) {
        employeeMap.put(employee.getId(), employee);
        return employee;
    }
    
    @PutMapping("/updateRole")
    public Employee updateRole(@RequestBody Employee employee) {
    	Employee emp = employeeMap.get(employee.getId());
    	emp.setRole(employee.getRole());
    	employeeMap.put(emp.getId(), emp);
    	
    	return emp;
    }

    @DeleteMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        if (employeeMap.remove(id) != null) {
            return "Employee deleted";
        } else {
            return "Employee not found";
        }
    }
}