package com.example.companymanagement.response;

import lombok.Data;

@Data
public class ErrorResponse {
    private String status = "Failed";
    private String message;
    private int code = 1;

    public ErrorResponse(String message) {
        this.message = message;
    }
}
