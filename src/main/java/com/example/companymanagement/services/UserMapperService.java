package com.example.companymanagement.services;

import com.example.companymanagement.entity.Module;
import com.example.companymanagement.entity.Permission;
import com.example.companymanagement.entity.User;
import com.example.companymanagement.entity.UserMapper;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.UserMapperMapper;
import com.example.companymanagement.repository.ModuleRepository;
import com.example.companymanagement.repository.PermissionRepository;
import com.example.companymanagement.repository.UserMapperRepository;
import com.example.companymanagement.repository.UserRepository;
import com.example.companymanagement.request.UserMapperRequest;
import com.example.companymanagement.response.UserAccessResponse;
import com.example.companymanagement.response.UserMapperResponse;
import com.example.companymanagement.utility.ObjectMapperUtilis;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserMapperService {

    private final UserMapperRepository userMapperRepository;
    private final UserMapperMapper userMapperMapper;
    private final UserRepository userRepository;
    private final ModuleRepository moduleRepository;
    private final PermissionRepository permissionRepository;

    public UserMapperResponse addMapping(UserMapperRequest request){

        log.info("[UserMapperService] [addMapping] :: Request :: {}",
                ObjectMapperUtilis.writeValueAsString(request));

        validateReferences(request.getUserId(), request.getModuleId(), request.getPermissionId());

        if(userMapperRepository.existsByUserIdAndModuleIdAndPermissionId(
                request.getUserId(),
                request.getModuleId(),
                request.getPermissionId()
        )){
            throw new ResourceFoundException("User Mapping Already Exists");
        }

        UserMapper userMapper = userMapperMapper.mapRequestToEntity(request);

        try{
            userMapper = userMapperRepository.save(userMapper);
        }catch (Exception ex){
            throw new SystemException();
        }

        return userMapperMapper.mapEntityToResponse(userMapper);
    }

    public List<UserMapperResponse> getAllMappings(){

        List<UserMapper> userMapperList = new LinkedList<>();

        try{
            userMapperList = userMapperRepository.findAll();
        }catch (Exception ex){
            throw new SystemException();
        }

        return userMapperMapper.mapEntitiesToResponses(userMapperList);
    }

    public UserMapperResponse getMappingById(long mappingId){

        log.info("[UserMapperService] [getMappingById] :: mappingId :: {}", mappingId);

        UserMapper userMapper = findMappingById(mappingId);

        return userMapperMapper.mapEntityToResponse(userMapper);
    }

    public List<UserMapperResponse> getMappingsByUserId(Long userId){

        log.info("[UserMapperService] [getMappingsByUserId] :: userId :: {}", userId);

        List<UserMapper> userMapperList;

        try{
            userMapperList = userMapperRepository.findByUserId(userId);
        }catch (Exception ex){
            throw new SystemException();
        }

        return userMapperMapper.mapEntitiesToResponses(userMapperList);
    }

    public List<UserAccessResponse> getLoggedInUserMappings(HttpServletRequest request){

        Long userId = (Long) request.getAttribute("userId");

        if(userId == null){
            throw new ResourceFoundException("User Not Found In Token");
        }

        User user = findUserById(userId);

        if(user.getRole() == null){
            throw new ResourceFoundException("Role Not Assigned To User");
        }

        List<UserMapper> userMapperList;

        try{
            userMapperList = userMapperRepository.findByUserId(userId);
        }catch (Exception ex){
            throw new SystemException();
        }

        List<UserAccessResponse> responses = new LinkedList<>();

        for(UserMapper userMapper : userMapperList){
            Module module = findModuleById(userMapper.getModuleId());
            Permission permission = findPermissionById(userMapper.getPermissionId());

            responses.add(
                    userMapperMapper.mapToUserAccessResponse(userMapper, module, permission)
            );
        }

        return responses;
    }

    public UserMapperResponse updateMappingById(long mappingId, UserMapperRequest request){

        log.info("[UserMapperService] [updateMappingById] :: mappingId :: {} :: Request :: {}",
                mappingId,
                ObjectMapperUtilis.writeValueAsString(request));

        validateReferences(request.getUserId(), request.getModuleId(), request.getPermissionId());

        UserMapper userMapper = findMappingById(mappingId);

        userMapperMapper.updateRequestToEntity(userMapper, request);

        try{
            userMapper = userMapperRepository.save(userMapper);
        }catch (Exception ex){
            throw new SystemException();
        }

        return userMapperMapper.mapEntityToResponse(userMapper);
    }

    public void deleteMappingById(long mappingId){

        UserMapper userMapper = findMappingById(mappingId);

        try{
            userMapperRepository.delete(userMapper);
        }catch (Exception ex){
            throw new SystemException();
        }
    }

    private UserMapper findMappingById(long mappingId){

        Optional<UserMapper> userMapper;

        try{
            userMapper = userMapperRepository.findById(mappingId);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(userMapper.isEmpty()){
            throw new ResourceFoundException("User Mapping Not Found");
        }

        return userMapper.get();
    }

    private void validateReferences(Long userId, Long moduleId, Long permissionId){
        findUserById(userId);
        findModuleById(moduleId);
        findPermissionById(permissionId);
    }

    private User findUserById(Long userId){

        Optional<User> user;

        try{
            user = userRepository.findById(userId);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(user.isEmpty()){
            throw new ResourceFoundException("User Not Found");
        }

        return user.get();
    }

    private Module findModuleById(Long moduleId){

        Optional<Module> module;

        try{
            module = moduleRepository.findById(moduleId);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(module.isEmpty()){
            throw new ResourceFoundException("Module Not Found");
        }

        return module.get();
    }

    private Permission findPermissionById(Long permissionId){

        Optional<Permission> permission;

        try{
            permission = permissionRepository.findById(permissionId);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(permission.isEmpty()){
            throw new ResourceFoundException("Permission Not Found");
        }

        return permission.get();
    }
}
