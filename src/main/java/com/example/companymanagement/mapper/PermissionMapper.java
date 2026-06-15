package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Permission;
import com.example.companymanagement.request.PermissionRequest;
import com.example.companymanagement.response.PermissionResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class PermissionMapper {

    // ================= REQUEST → ENTITY =================
    public Permission mapRequestToEntity(PermissionRequest permissionRequest){
        return updateRequestToEntity(null , permissionRequest);
    }

    public Permission updateRequestToEntity(Permission permission , PermissionRequest permissionRequest){

        if(Objects.isNull(permission)){
            permission = new Permission();
        }

        if(Objects.nonNull(permissionRequest)){
            permission.setName(permissionRequest.getName());
        }

        return permission;
    }

    // ================= ENTITY → RESPONSE =================
    public PermissionResponse mapEntityToResponse(Permission permission){
        return updateEntityToResponse(null , permission);
    }

    public PermissionResponse updateEntityToResponse(PermissionResponse permissionResponse , Permission permission){

        if(Objects.isNull(permissionResponse)){
            permissionResponse = new PermissionResponse();
        }

        if(Objects.nonNull(permission)){
            permissionResponse.setId(permission.getId());
            permissionResponse.setName(permission.getName());
            permissionResponse.setIsActive(permission.getIsActive());
        }

        return permissionResponse;
    }

    // ================= ENTITY LIST → RESPONSE LIST =================
    public List<PermissionResponse> mapEntitiesToResponses(List<Permission> permissionList){
        return updateEntitiesToResponses(null , permissionList);
    }

    public List<PermissionResponse> updateEntitiesToResponses(List<PermissionResponse> permissionResponses ,
                                                              List<Permission> permissionList){

        if(Objects.isNull(permissionResponses)){
            permissionResponses = new LinkedList<>();
        }

        if(Objects.nonNull(permissionList)){
            for(Permission permission : permissionList){
                permissionResponses.add(mapEntityToResponse(permission));
            }
        }

        return permissionResponses;
    }
}