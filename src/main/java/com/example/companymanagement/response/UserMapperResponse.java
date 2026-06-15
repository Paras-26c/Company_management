package com.example.companymanagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserMapperResponse {

    private Long id;
    private Long userId;
    private Long moduleId;
    private Long permissionId;
}
