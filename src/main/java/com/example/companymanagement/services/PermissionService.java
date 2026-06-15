package com.example.companymanagement.services;

import com.example.companymanagement.entity.Permission;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.PermissionMapper;
import com.example.companymanagement.repository.PermissionRepository;
import com.example.companymanagement.request.PermissionRequest;
import com.example.companymanagement.response.PermissionResponse;
import com.example.companymanagement.utility.ObjectMapperUtilis;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PermissionService {

    private final PermissionRepository permissionRepository;
    private final PermissionMapper permissionMapper;

    // ================= ADD =================
    public PermissionResponse addPermission(PermissionRequest permissionRequest){

        log.info("[PermissionService] [addPermission] :: Request :: {}",
                ObjectMapperUtilis.writeValueAsString(permissionRequest));

        Permission permission = permissionMapper.mapRequestToEntity(permissionRequest);

        try{
            permission = permissionRepository.save(permission);
        }catch (Exception ex){
            throw new SystemException();
        }

        return permissionMapper.mapEntityToResponse(permission);
    }

    // ================= GET ALL =================
    public List<PermissionResponse> getAllPermissions(){

        List<Permission> permissionList = new LinkedList<>();

        try{
            permissionList = permissionRepository.findAll();
        }catch (Exception ex){
            throw new SystemException();
        }

        return permissionMapper.mapEntitiesToResponses(permissionList);
    }

    // ================= GET BY ID =================
    public PermissionResponse getPermissionById(long permissionId){

        log.info("[PermissionService] [getPermissionById] :: permissionId :: {}", permissionId);

        Permission permission = findPermissionById(permissionId);

        return permissionMapper.mapEntityToResponse(permission);
    }

    // ================= UPDATE =================
    public PermissionResponse updatePermissionById(long permissionId, PermissionRequest permissionRequest){

        log.info("[PermissionService] [updatePermissionById] :: permissionId :: {} :: Request :: {}",
                permissionId,
                ObjectMapperUtilis.writeValueAsString(permissionRequest));

        Permission permission = findPermissionById(permissionId);

        permissionMapper.updateRequestToEntity(permission, permissionRequest);

        try{
            permissionRepository.save(permission);
        }catch (Exception ex){
            throw new SystemException();
        }

        return permissionMapper.mapEntityToResponse(permission);
    }

    // ================= DELETE =================
    public void deletePermissionById(long permissionId){

        Permission permission = findPermissionById(permissionId);

        try{
            permissionRepository.delete(permission);
        }catch (Exception ex){
            throw new SystemException();
        }
    }

    // ================= PRIVATE METHODS =================
    private Permission findPermissionById(long id){

        Optional<Permission> permission;

        try{
            permission = permissionRepository.findById(id);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(permission.isEmpty()){
            throw new ResourceFoundException("Permission Not Found");
        }

        return permission.get();
    }
}