package com.example.companymanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "files")
@Data
public class Files {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fileName;
    private String fileUrl;
    private String type;   // TEXT IMAGE VIDEO DOCUMENT
    private Boolean isActive = true;
    private LocalDateTime createdAt = LocalDateTime.now();

}