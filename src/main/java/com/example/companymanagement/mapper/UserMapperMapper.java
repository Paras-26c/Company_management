package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Module;
import com.example.companymanagement.entity.Permission;
import com.example.companymanagement.entity.UserMapper;
import com.example.companymanagement.request.UserMapperRequest;
import com.example.companymanagement.response.UserAccessResponse;
import com.example.companymanagement.response.UserMapperResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class UserMapperMapper {

    public UserMapper mapRequestToEntity(UserMapperRequest request){
        return updateRequestToEntity(null, request);
    }

    public UserMapper updateRequestToEntity(UserMapper userMapper, UserMapperRequest request){

        if(Objects.isNull(userMapper)){
            userMapper = new UserMapper();
        }

        if(Objects.nonNull(request)){
            userMapper.setUserId(request.getUserId());
            userMapper.setModuleId(request.getModuleId());
            userMapper.setPermissionId(request.getPermissionId());
        }

        return userMapper;
    }

    public UserMapperResponse mapEntityToResponse(UserMapper userMapper){
        return updateEntityToResponse(null, userMapper);
    }

    public UserMapperResponse updateEntityToResponse(UserMapperResponse response, UserMapper userMapper){

        if(Objects.isNull(response)){
            response = new UserMapperResponse();
        }

        if(Objects.nonNull(userMapper)){
            response.setId(userMapper.getId());
            response.setUserId(userMapper.getUserId());
            response.setModuleId(userMapper.getModuleId());
            response.setPermissionId(userMapper.getPermissionId());
        }

        return response;
    }

    public List<UserMapperResponse> mapEntitiesToResponses(List<UserMapper> userMapperList){
        return updateEntitiesToResponses(null, userMapperList);
    }

    public List<UserMapperResponse> updateEntitiesToResponses(
            List<UserMapperResponse> responses,
            List<UserMapper> userMapperList){

        if(Objects.isNull(responses)){
            responses = new LinkedList<>();
        }

        if(Objects.nonNull(userMapperList)){
            for(UserMapper userMapper : userMapperList){
                responses.add(mapEntityToResponse(userMapper));
            }
        }

        return responses;
    }

    public UserAccessResponse mapToUserAccessResponse(UserMapper userMapper, Module module, Permission permission){

        UserAccessResponse response = new UserAccessResponse();

        if(Objects.nonNull(userMapper)){
            response.setUserId(userMapper.getUserId());
            response.setModuleId(userMapper.getModuleId());
            response.setPermissionId(userMapper.getPermissionId());
        }

        if(Objects.nonNull(module)){
            response.setModuleName(module.getName());
        }

        if(Objects.nonNull(permission)){
            response.setPermissionName(permission.getName());
        }

        return response;
    }

    public UserAccessResponse mapAdminAccessResponse(Long userId, Module module, Permission permission){

        UserAccessResponse response = new UserAccessResponse();

        response.setUserId(userId);

        if(Objects.nonNull(module)){
            response.setModuleId(module.getId());
            response.setModuleName(module.getName());
        }

        if(Objects.nonNull(permission)){
            response.setPermissionId(permission.getId());
            response.setPermissionName(permission.getName());
        }

        return response;
    }
}
