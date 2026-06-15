package com.example.companymanagement.request;

import lombok.Data;

@Data
public class FileRequest {

    private String fileName;
    private String fileUrl;
    private String type; //// TEXT IMAGE VIDEO DOCUMENT

}