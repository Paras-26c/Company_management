package com.example.companymanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "user_mappers")
@Data
public class UserMapper {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "module_id")
    private Long moduleId;

    @Column(name = "permission_id")
    private Long permissionId;
}
