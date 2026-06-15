package com.example.companymanagement.response;

import lombok.Data;

@Data
public class PermissionResponse {

    private Long id;
    private String name;
    private Boolean isActive;
}