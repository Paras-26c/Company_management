package com.example.companymanagement.request;

import lombok.Data;

@Data
public class ClientFileMappingRequest {

    private Long clientId;
    private Long companyId;
    private Long botId;
    private Long fileId;
}