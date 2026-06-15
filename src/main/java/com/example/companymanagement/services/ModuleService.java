package com.example.companymanagement.services;

import com.example.companymanagement.entity.Module;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.ModuleMapper;
import com.example.companymanagement.repository.ModuleRepository;
import com.example.companymanagement.request.ModuleRequest;
import com.example.companymanagement.response.ModuleResponse;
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
public class ModuleService {

    private final ModuleRepository moduleRepository;
    private final ModuleMapper moduleMapper;

    // ================= ADD =================
    public ModuleResponse addModule(ModuleRequest moduleRequest){

        log.info("[ModuleService] [addModule] :: Request :: {}",
                ObjectMapperUtilis.writeValueAsString(moduleRequest));

        Module module = moduleMapper.mapRequestToEntity(moduleRequest);

        try{
            module = moduleRepository.save(module);
        }catch (Exception ex){
            throw new SystemException();
        }

        return moduleMapper.mapEntityToResponse(module);
    }

    // ================= GET ALL =================
    public List<ModuleResponse> getAllModules(){

        List<Module> moduleList = new LinkedList<>();

        try{
            moduleList = moduleRepository.findAll();
        }catch (Exception ex){
            throw new SystemException();
        }

        return moduleMapper.mapEntitiesToResponses(moduleList);
    }

    // ================= GET BY ID =================
    public ModuleResponse getModuleById(long moduleId){

        log.info("[ModuleService] [getModuleById] :: moduleId :: {}", moduleId);

        Module module = findModuleById(moduleId);

        return moduleMapper.mapEntityToResponse(module);
    }

    // ================= UPDATE =================
    public ModuleResponse updateModuleById(long moduleId, ModuleRequest moduleRequest){

        log.info("[ModuleService] [updateModuleById] :: moduleId :: {} :: Request :: {}",
                moduleId,
                ObjectMapperUtilis.writeValueAsString(moduleRequest));

        Module module = findModuleById(moduleId);

        moduleMapper.updateRequestToEntity(module, moduleRequest);

        try{
            moduleRepository.save(module);
        }catch (Exception ex){
            throw new SystemException();
        }

        return moduleMapper.mapEntityToResponse(module);
    }

    // ================= DELETE =================
    public void deleteModuleById(long moduleId){

        Module module = findModuleById(moduleId);

        try{
            moduleRepository.delete(module);
        }catch (Exception ex){
            throw new SystemException();
        }
    }

    // ================= PRIVATE METHODS =================
    private Module findModuleById(long id){

        Optional<Module> module;

        try{
            module = moduleRepository.findById(id);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(module.isEmpty()){
            throw new ResourceFoundException("Module Not Found");
        }

        return module.get();
    }
}