package com.example.DTO;

public class AuthResponse {

    private String token;
    private String message;

    // ✅ Constructor
    public AuthResponse(String token, String message) {
        this.token = token;
        this.message = message;
    }

    // ✅ Getters (needed for JSON serialization)
    public String getToken() {
        return token;
    }

    public String getMessage() {
        return message;
    }

    // ✅ Optional Setters (not required unless you plan to modify fields)
    public void setToken(String token) {
        this.token = token;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
