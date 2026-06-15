package com.example.companymanagement.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="clients")
@Data
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String mobileNo;
    private String emailId;

    @ManyToOne
    @JoinColumn(name = "company_id")   // foreign key column
    private Company company;
}