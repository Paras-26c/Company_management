package com.example.companymanagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientFileMappingResponse {

    private Long id;
    private Long clientId;
    private Long companyId;
    private Long botId;
    private Long fileId;
}