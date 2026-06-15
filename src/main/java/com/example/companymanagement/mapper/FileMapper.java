package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Files;
import com.example.companymanagement.request.FileRequest;
import com.example.companymanagement.response.FileResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class FileMapper {

    // REQUEST → ENTITY
    public Files mapRequestToEntity(FileRequest fileRequest){
        return updateRequestToEntity(null , fileRequest);
    }

    public Files updateRequestToEntity(Files file , FileRequest fileRequest){

        if(Objects.isNull(file)){
            file = new Files();
        }

        if(Objects.nonNull(fileRequest)){
            file.setFileName(fileRequest.getFileName());
            file.setFileUrl(fileRequest.getFileUrl());
            file.setType(fileRequest.getType());
          //  file.setUploadedBy(fileRequest.getUploadedBy());
        }

        return file;
    }

    // ENTITY → RESPONSE
    public FileResponse mapEntityToResponse(Files file){
        return updateEntityToResponse(null , file);
    }

    public FileResponse updateEntityToResponse(FileResponse fileResponse , Files file){

        if(Objects.isNull(fileResponse)){
            fileResponse = new FileResponse();
        }

        if(Objects.nonNull(file)){
            fileResponse.setId(file.getId());
            fileResponse.setFileName(file.getFileName());
            fileResponse.setFileUrl(file.getFileUrl());
            fileResponse.setType(file.getType());
            fileResponse.setIsActive(file.getIsActive());
           // fileResponse.setUploadedBy(file.getUploadedBy());
        }

        return fileResponse;
    }

    // ENTITY LIST → RESPONSE LIST
    public List<FileResponse> mapEntitiesToResponses(List<Files> fileList){
        return updateEntitiesToResponses(null , fileList);
    }

    public List<FileResponse> updateEntitiesToResponses(List<FileResponse> fileResponses ,
                                                        List<Files> fileList){

        if(Objects.isNull(fileResponses)){
            fileResponses = new LinkedList<>();
        }

        if(Objects.nonNull(fileList)){
            for(Files file : fileList){
                fileResponses.add(mapEntityToResponse(file));
            }
        }

        return fileResponses;
    }
}