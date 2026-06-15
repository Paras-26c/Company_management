package com.example.companymanagement.response;

import lombok.Data;

@Data
public class SuccessResponse<T> {
    private String status= "Success";
    private T data;
    private int code = 0;

    public SuccessResponse(T data) {
        this.data = data;
    }
}
