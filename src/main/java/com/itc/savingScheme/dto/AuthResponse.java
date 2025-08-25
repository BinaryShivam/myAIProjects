package com.itc.savingScheme.dto;

/**
 * AuthResponse is a DTO class that represents the response sent to the client
 * after a successful authentication or registration.
 * It contains a message and a token.
 */
public class AuthResponse {
    private String message;
    private String token;

    public AuthResponse(String message, String token) {
        this.message = message;
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
