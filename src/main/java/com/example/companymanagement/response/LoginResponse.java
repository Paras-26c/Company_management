package com.example.companymanagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    private Long userId;
    private String email;
    private String token;

    // THIS IS CHANGE
    private String role;
    private Long companyId;
    private Long clientId;
    private Long employeeId;
    // THIS IS CHANGE
    private String companyName;

}
