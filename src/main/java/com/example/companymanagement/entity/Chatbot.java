package com.example.companymanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "chatbots")
@Data
public class Chatbot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String botName;

    @Column(length = 1000)
    private String description;

    private String avatarUrl;   // saved file url
    private Long clientId;
    private String botToken;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}
