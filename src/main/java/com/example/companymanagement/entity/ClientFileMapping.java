package com.example.companymanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "client_file_mapping")
@Data
public class ClientFileMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long clientId;
    private Long companyId;
    private Long botId;
    private Long fileId;
}
