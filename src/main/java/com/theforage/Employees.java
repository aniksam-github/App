package com.theforage;

import java.util.ArrayList;
import java.util.List;

public class Employees {
    private List<employee> employeeList = new ArrayList<>();

    public Employees(){

    }

    public Employees(List<employee> employeeList) {
        this.employeeList = employeeList;
    }


    public void addEmployee(employee employee){
        this.employeeList.add(employee);
    }
}
