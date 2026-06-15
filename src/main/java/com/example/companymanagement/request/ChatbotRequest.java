package com.example.companymanagement.request;

import lombok.Data;

@Data
public class ChatbotRequest {

    private String botName;
    private String description;
    private String avatarUrl;
    private Long companyId;
    private Long clientId;   // ADD
}
