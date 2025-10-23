package com.system.user;

public abstract class User {
    protected int id;
    protected String email;
    protected String password;

    public User(int id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    
    // Abstract method
    public abstract String getRole();
}

