package com.example.companymanagement.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponse {
    private long id;
    private String name;
    private String mobileNo;
    private String emailId;
    private Long companyId;
    //private String companyName;

}
