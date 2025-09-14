package com.theforage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EmployeeManager {
    public Employees initializEmployees(){
        employee e1 = new employee(1, "Aniket", "Samanta", "aniksam2000@outlook.com", "software engineer intern");
        employee e2 = new employee(2, "Aditya", "Barnwal", "aditya@gmail.com", "Data Analyst");
        employee e3 = new employee(3, "Abhishek", "Mandal", "abhishekmandal222@gmail.com", "senior software engineer");


        //Add them to a list
        List<employee> employeeList = new ArrayList<>();
        employeeList.add(e1);
        employeeList.add(e2);
        employeeList.add(e3);

        return new Employees(employeeList);
    }
}
