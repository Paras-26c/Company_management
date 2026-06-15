package com.example.companymanagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeResponse {
    private long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String designation;
    private String department;
    private LocalDate joinDate;
    private Long companyId;

}
