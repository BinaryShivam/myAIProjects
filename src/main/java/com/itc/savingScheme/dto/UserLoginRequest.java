package com.itc.savingScheme.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * UserLoginRequest is a DTO class that represents the request sent by the user
 * to log in to the application. It contains fields for email and password.
 */
public class UserLoginRequest {
    @NotBlank
    private String email;

    @NotBlank
    private String password;
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public UserLoginRequest() {
    }
    public UserLoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }
}
