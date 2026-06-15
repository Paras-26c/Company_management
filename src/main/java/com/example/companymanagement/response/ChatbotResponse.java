package com.example.companymanagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatbotResponse {

    private Long id;
    private String botName;
    private String description;
    private String avatarUrl;
    private Long companyId;
    private String companyName;
}
