package com.system.admin.model;

import com.system.user.User;

public class Admin extends User {

    private String full_name;
    private String role;

    public Admin(int id, String full_name, String email, String password, String role) {
        super(id, email, password); // Call parent constructor
        this.full_name = full_name;
        this.role = role;
    }

    public String getFull_name() {
        return full_name;
    }

    @Override
    public String getRole() {
        return role;
    }
}
