package com.example.companymanagement.services;

import com.example.companymanagement.entity.ClientFileMapping;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.ClientFileMappingMapper;
import com.example.companymanagement.repository.ClientFileMappingRepository;
import com.example.companymanagement.request.ClientFileMappingRequest;
import com.example.companymanagement.response.ClientFileMappingResponse;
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
public class ClientFileMappingService {

    private final ClientFileMappingRepository clientFileMappingRepository;
    private final ClientFileMappingMapper clientFileMappingMapper;

    // ================= ADD MAPPING =================
    public ClientFileMappingResponse addMapping(ClientFileMappingRequest request){

        log.info("[ClientFileMappingService] [addMapping] :: Request :: {}",
                ObjectMapperUtilis.writeValueAsString(request));

        ClientFileMapping mapping = clientFileMappingMapper.mapRequestToEntity(request);

        try{
            mapping = clientFileMappingRepository.save(mapping);
        }catch (Exception ex){
            throw new SystemException();
        }

        return clientFileMappingMapper.mapEntityToResponse(mapping);
    }

    // ================= GET ALL =================
    // THIS IS CHANGE
    public List<ClientFileMappingResponse> getAllMappings(HttpServletRequest request){

        String role = (String) request.getAttribute("role");
        Long companyId = (Long) request.getAttribute("companyId");
        Long clientId = (Long) request.getAttribute("clientId");

        List<ClientFileMapping> mappingList = new LinkedList<>();

        try{
            mappingList = clientFileMappingRepository.findAll();
        }catch (Exception ex){
            throw new SystemException();
        }

        if("ADMIN".equals(role)){
            return clientFileMappingMapper.mapEntitiesToResponses(mappingList);
        }

        if("CLIENT".equals(role)){
            List<ClientFileMapping> filtered = mappingList.stream()
                    .filter(mapping -> mapping.getClientId() != null
                            && mapping.getClientId().equals(clientId))
                    .toList();

            return clientFileMappingMapper.mapEntitiesToResponses(filtered);
        }

        if("EMPLOYEE".equals(role)){
            List<ClientFileMapping> filtered = mappingList.stream()
                    .filter(mapping -> mapping.getCompanyId() != null
                            && mapping.getCompanyId().equals(companyId))
                    .toList();

            return clientFileMappingMapper.mapEntitiesToResponses(filtered);
        }

        throw new ResourceFoundException("Unauthorized");
    }

    // ================= GET BY ID =================
    // THIS IS CHANGE
    public ClientFileMappingResponse getMappingById(long mappingId, HttpServletRequest request){

        log.info("[ClientFileMappingService] [getMappingById] :: mappingId :: {}", mappingId);

        ClientFileMapping mapping = findMappingById(mappingId);

        validateMappingAccess(mapping, request);

        return clientFileMappingMapper.mapEntityToResponse(mapping);
    }

    private ClientFileMapping findMappingById(long mappingId){

        Optional<ClientFileMapping> mapping;

        try{
            mapping = clientFileMappingRepository.findById(mappingId);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(mapping.isEmpty()){
            throw new ResourceFoundException("Mapping Not Found");
        }

        return mapping.get();
    }

    // THIS IS CHANGE
    private void validateMappingAccess(ClientFileMapping mapping, HttpServletRequest request){

        String role = (String) request.getAttribute("role");
        Long companyId = (Long) request.getAttribute("companyId");
        Long clientId = (Long) request.getAttribute("clientId");

        if("ADMIN".equals(role)){
            return;
        }

        if("CLIENT".equals(role)
                && mapping.getClientId() != null
                && mapping.getClientId().equals(clientId)){
            return;
        }

        if("EMPLOYEE".equals(role)
                && mapping.getCompanyId() != null
                && mapping.getCompanyId().equals(companyId)){
            return;
        }

        throw new ResourceFoundException("You are not allowed to access this mapping");
    }
}
