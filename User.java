package com.dto;

public class User {

    private String loginId;
    private String password;
    private String role;

    public User() {
    	
    }

    public User(String loginId, String password, String role) {
        this.loginId = loginId;
        this.password = password;
        this.role = role;
    }

    public String getLoginId() {
        return loginId;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }
}
