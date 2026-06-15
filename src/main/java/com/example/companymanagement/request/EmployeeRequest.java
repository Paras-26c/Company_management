package com.example.companymanagement.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EmployeeRequest {
    private String fullName;
    private String email;
    private String phoneNumber;
    private String designation;
    private String department;
    private LocalDate joinDate;

}
