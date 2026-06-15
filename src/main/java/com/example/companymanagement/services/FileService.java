package com.example.companymanagement.services;

import com.example.companymanagement.entity.Files;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.FileMapper;
import com.example.companymanagement.repository.ClientFileMappingRepository;
import com.example.companymanagement.repository.FilesRepository;
import com.example.companymanagement.request.FileRequest;
import com.example.companymanagement.response.FileResponse;
import com.example.companymanagement.utility.ObjectMapperUtilis;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileService {

    private final FilesRepository filesRepository;
    private final FileMapper fileMapper;
    private final ClientFileMappingRepository mappingRepository;

    // ================= ADD =================
    // THIS IS CHANGE
    public FileResponse addFile(FileRequest fileRequest, HttpServletRequest request){

        log.info("[FileService] [addFile] :: Request :: {}",
                ObjectMapperUtilis.writeValueAsString(fileRequest));

        String role = (String) request.getAttribute("role");

        if("EMPLOYEE".equals(role)){
            throw new ResourceFoundException("Employees are not allowed to upload files");
        }

        Files file = fileMapper.mapRequestToEntity(fileRequest);

        try{
            file = filesRepository.save(file);
        }catch (Exception ex){
            throw new SystemException();
        }

        return fileMapper.mapEntityToResponse(file);
    }

    // ================= GET ALL =================
    public List<FileResponse> getAllFiles(HttpServletRequest request){

        String role = (String) request.getAttribute("role");
        Long companyId = (Long) request.getAttribute("companyId");
        Long clientId = (Long) request.getAttribute("clientId");

        List<Files> fileList = new LinkedList<>();

        try{

            if("ADMIN".equals(role)){
                fileList = filesRepository.findAll();
            }
            else if("CLIENT".equals(role)){
                List<Long> fileIds = mappingRepository.findFileIdsByClientId(clientId);
                fileList = filesRepository.findAllById(fileIds);
            }
            else if("EMPLOYEE".equals(role)){
                List<Long> fileIds = mappingRepository.findFileIdsByCompanyId(companyId);
                fileList = filesRepository.findAllById(fileIds);
            }
            else{
                throw new RuntimeException("Unauthorized");
            }

        }catch (Exception ex){
            throw new SystemException();
        }

        return fileMapper.mapEntitiesToResponses(fileList);
    }

    // ================= GET BY ID =================
    // THIS IS CHANGE
    public FileResponse getFileById(long fileId, HttpServletRequest request){

        log.info("[FileService] [getFileById] :: fileId :: {}", fileId);

        validateFileAccess(fileId, request);

        Files file = findFileById(fileId);

        return fileMapper.mapEntityToResponse(file);
    }

    // ================= DELETE =================
    // THIS IS CHANGE
    @Transactional
    public String deleteFile(long fileId, HttpServletRequest request){

        String role = (String) request.getAttribute("role");

        if("EMPLOYEE".equals(role)){
            throw new ResourceFoundException("Employees are not allowed to delete files");
        }

        validateFileAccess(fileId, request);

        mappingRepository.deleteByFileId(fileId);

        Files file = findFileById(fileId);

        try{
            filesRepository.delete(file);
        }catch (Exception ex){
            throw new SystemException();
        }

        return "File Deleted Successfully";
    }

    // ================= UPDATE =================
    // THIS IS CHANGE
    public FileResponse updateFile(long fileId , FileRequest fileRequest, HttpServletRequest request){

        log.info("[FileService] [updateFile] :: fileId :: {} , Request :: {}",
                fileId, ObjectMapperUtilis.writeValueAsString(fileRequest));

        String role = (String) request.getAttribute("role");

        if("EMPLOYEE".equals(role)){
            throw new ResourceFoundException("Employees are not allowed to update files");
        }

        validateFileAccess(fileId, request);

        Files existingFile = findFileById(fileId);

        existingFile.setFileName(fileRequest.getFileName());
        existingFile.setFileUrl(fileRequest.getFileUrl());
        existingFile.setType(fileRequest.getType());

        try{
            existingFile = filesRepository.save(existingFile);
        }catch (Exception ex){
            throw new SystemException();
        }

        return fileMapper.mapEntityToResponse(existingFile);
    }

    private Files findFileById(long fileId){

        Optional<Files> file;

        try{
            file = filesRepository.findById(fileId);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(file.isEmpty()){
            throw new ResourceFoundException("File Not Found");
        }

        return file.get();
    }

    // THIS IS CHANGE
    private void validateFileAccess(long fileId, HttpServletRequest request){

        String role = (String) request.getAttribute("role");
        Long companyId = (Long) request.getAttribute("companyId");
        Long clientId = (Long) request.getAttribute("clientId");

        if("ADMIN".equals(role)){
            return;
        }

        if("CLIENT".equals(role)){
            List<Long> fileIds = mappingRepository.findFileIdsByClientId(clientId);

            if(!fileIds.contains(fileId)){
                throw new ResourceFoundException("You are not allowed to access this file");
            }

            return;
        }

        if("EMPLOYEE".equals(role)){
            List<Long> fileIds = mappingRepository.findFileIdsByCompanyId(companyId);

            if(!fileIds.contains(fileId)){
                throw new ResourceFoundException("You are not allowed to access this file");
            }

            return;
        }

        throw new ResourceFoundException("Unauthorized");
    }
}
