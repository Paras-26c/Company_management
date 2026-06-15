package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Module;
import com.example.companymanagement.request.ModuleRequest;
import com.example.companymanagement.response.ModuleResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class ModuleMapper {

    // ================= REQUEST → ENTITY =================
    public Module mapRequestToEntity(ModuleRequest moduleRequest){
        return updateRequestToEntity(null , moduleRequest);
    }

    public Module updateRequestToEntity(Module module , ModuleRequest moduleRequest){

        if(Objects.isNull(module)){
            module = new Module();
        }

        if(Objects.nonNull(moduleRequest)){
            module.setName(moduleRequest.getName());
        }

        return module;
    }

    // ================= ENTITY → RESPONSE =================
    public ModuleResponse mapEntityToResponse(Module module){
        return updateEntityToResponse(null , module);
    }

    public ModuleResponse updateEntityToResponse(ModuleResponse moduleResponse , Module module){

        if(Objects.isNull(moduleResponse)){
            moduleResponse = new ModuleResponse();
        }

        if(Objects.nonNull(module)){
            moduleResponse.setId(module.getId());
            moduleResponse.setName(module.getName());
            moduleResponse.setIsActive(module.getIsActive());
        }

        return moduleResponse;
    }

    // ================= ENTITY LIST → RESPONSE LIST =================
    public List<ModuleResponse> mapEntitiesToResponses(List<Module> moduleList){
        return updateEntitiesToResponses(null , moduleList);
    }

    public List<ModuleResponse> updateEntitiesToResponses(List<ModuleResponse> moduleResponses ,
                                                          List<Module> moduleList){

        if(Objects.isNull(moduleResponses)){
            moduleResponses = new LinkedList<>();
        }

        if(Objects.nonNull(moduleList)){
            for(Module module : moduleList){
                moduleResponses.add(mapEntityToResponse(module));
            }
        }

        return moduleResponses;
    }
}