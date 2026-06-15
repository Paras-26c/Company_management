package com.example.companymanagement.request;

import lombok.Data;

@Data
public class UserMapperRequest {

    private Long userId;
    private Long moduleId;
    private Long permissionId;
}
