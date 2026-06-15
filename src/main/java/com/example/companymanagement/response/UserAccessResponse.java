package com.example.companymanagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAccessResponse {

    private Long userId;
    private Long moduleId;
    private String moduleName;
    private Long permissionId;
    private String permissionName;
}
