package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.ClientFileMapping;
import com.example.companymanagement.request.ClientFileMappingRequest;
import com.example.companymanagement.response.ClientFileMappingResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class ClientFileMappingMapper {

    // REQUEST → ENTITY
    public ClientFileMapping mapRequestToEntity(ClientFileMappingRequest request){
        return updateRequestToEntity(null , request);
    }

    public ClientFileMapping updateRequestToEntity(ClientFileMapping mapping ,
                                                   ClientFileMappingRequest request){

        if(Objects.isNull(mapping)){
            mapping = new ClientFileMapping();
        }

        if(Objects.nonNull(request)){
            mapping.setClientId(request.getClientId());
            mapping.setCompanyId(request.getCompanyId());
            mapping.setBotId(request.getBotId());
            mapping.setFileId(request.getFileId());
        }

        return mapping;
    }

    // ENTITY → RESPONSE
    public ClientFileMappingResponse mapEntityToResponse(ClientFileMapping mapping){
        return updateEntityToResponse(null , mapping);
    }

    public ClientFileMappingResponse updateEntityToResponse(ClientFileMappingResponse response ,
                                                            ClientFileMapping mapping){

        if(Objects.isNull(response)){
            response = new ClientFileMappingResponse();
        }

        if(Objects.nonNull(mapping)){
            response.setId(mapping.getId());
            response.setClientId(mapping.getClientId());
            response.setCompanyId(mapping.getCompanyId());
            response.setBotId(mapping.getBotId());
            response.setFileId(mapping.getFileId());
        }

        return response;
    }

    // ENTITY LIST → RESPONSE LIST
    public List<ClientFileMappingResponse> mapEntitiesToResponses(List<ClientFileMapping> mappingList){
        return updateEntitiesToResponses(null , mappingList);
    }

    public List<ClientFileMappingResponse> updateEntitiesToResponses(
            List<ClientFileMappingResponse> responses ,
            List<ClientFileMapping> mappingList){

        if(Objects.isNull(responses)){
            responses = new LinkedList<>();
        }

        if(Objects.nonNull(mappingList)){
            for(ClientFileMapping mapping : mappingList){
                responses.add(mapEntityToResponse(mapping));
            }
        }

        return responses;
    }
}