package com.example.companymanagement.entity;

import jakarta.persistence.*;
import jdk.jfr.Enabled;
import lombok.Data;
import java.time.LocalDate;
@Entity
@Table(name="employees")
@Data

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String designation;
    private String department;
    private LocalDate joinDate;
    @ManyToOne
    @JoinColumn(name="company_id")
    private Company company;
}
