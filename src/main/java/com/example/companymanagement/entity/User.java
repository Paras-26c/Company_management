package com.example.companymanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String password;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

    @Column(name = "company_id")
    private Long companyId;

    @Column(name = "client_id")
    private Long clientId;

    // THIS IS CHANGE
    @Column(name = "employee_id")
    private Long employeeId;
}
