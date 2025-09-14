package com.theforage;

import org.springframework.web.bind.annotation.*;



@RestController
public class EmployeeController {

    private final EmployeeManager employeeManager = new EmployeeManager();
    private final Employees employees = employeeManager.initializEmployees();


    // GET - fetch all employees
    @GetMapping("/Employees")
    public Employees getEmployees(){
        return employees;
    }

    // POST - add new employee
    @PostMapping("/Employees")
    public Employees addEmployee(@RequestBody employee employee){
        employees.addEmployee(employee);
        return employees;
    }
}