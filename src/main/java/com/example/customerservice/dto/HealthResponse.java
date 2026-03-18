package com.example.customerservice.dto;

/**
 * DTO representing the response for GET /api/health.
 */
public class HealthResponse {

    private String message;

    public HealthResponse() {}

    public HealthResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
