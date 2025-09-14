package com.theforage;

import lombok.Data;

@Data
public class employee {
    private int employee_id;
    private String first_name;
    private String last_name;
    private String email;
    private String title;

    public employee() {} // default constructor

    public employee(int employee_id, String first_name, String last_name, String email, String title) {
        this.employee_id = employee_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.title = title;
    }
}
