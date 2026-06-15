package com.example.companymanagement.services;

import com.example.companymanagement.entity.Client;
import com.example.companymanagement.entity.Company;
import com.example.companymanagement.entity.Role;
import com.example.companymanagement.entity.User;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.ClientMapper;
import com.example.companymanagement.repository.ClientRepository;
import com.example.companymanagement.repository.CompanyRepository;
import com.example.companymanagement.repository.RoleRepository;
import com.example.companymanagement.repository.UserRepository;
import com.example.companymanagement.request.ClientRequest;
import com.example.companymanagement.response.ClientResponse;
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
public class ClientService {

    private final ClientRepository clientRepository;
    private final CompanyRepository companyRepository;
    private final ClientMapper clientMapper;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    // ================= ADD CLIENT =================
    public ClientResponse addClientUnderCompany(long companyId, ClientRequest clientRequest){

        log.info("[ClientService] [addClientUnderCompany] :: companyId :: {} :: Request :: {}",
                companyId,
                ObjectMapperUtilis.writeValueAsString(clientRequest));

        Company company = findCompanyById(companyId);

        Client client = clientMapper.mapRequestToEntity(clientRequest);
        client.setCompany(company);

        try{
            client = clientRepository.save(client);
        }catch (Exception ex){
            throw new SystemException();
        }

        syncClientUser(client);

        return clientMapper.mapEntityToResponse(client);
    }

    // ================= GET ALL =================
    // THIS IS CHANGE
    public List<ClientResponse> getAllClients(HttpServletRequest request){

        String role = (String) request.getAttribute("role");
        Long companyId = (Long) request.getAttribute("companyId");
        Long clientId = (Long) request.getAttribute("clientId");

        List<Client> clientList = new LinkedList<>();

        try{
            clientList = clientRepository.findAll();
        }catch (Exception ex){
            throw new SystemException();
        }

        if("ADMIN".equals(role)){
            return clientMapper.mapEntitiesToResponses(clientList);
        }

        if("EMPLOYEE".equals(role)){
            List<Client> filteredClients = clientList.stream()
                    .filter(client -> client.getCompany() != null
                            && client.getCompany().getId().equals(companyId))
                    .toList();

            return clientMapper.mapEntitiesToResponses(filteredClients);
        }

        if("CLIENT".equals(role)){
            List<Client> filteredClients = clientList.stream()
                    .filter(client -> client.getId().equals(clientId))
                    .toList();

            return clientMapper.mapEntitiesToResponses(filteredClients);
        }

        throw new ResourceFoundException("Unauthorized");
    }

    // ================= GET BY COMPANY + ID =================
    public ClientResponse getClientByCompanyAndClientId(long companyId, long clientId){

        log.info("CompanyId :: {} :: ClientId :: {}", companyId, clientId);

        Client client = findClientByCompanyAndClientId(companyId, clientId);

        return clientMapper.mapEntityToResponse(client);
    }

    // ================= UPDATE =================
    public ClientResponse updateClientById(long clientId, ClientRequest clientRequest){

        log.info("ClientId :: {} :: Request :: {}",
                clientId,
                ObjectMapperUtilis.writeValueAsString(clientRequest));

        Client client = findClientById(clientId);

        clientMapper.updateRequestToEntity(client, clientRequest);

        try{
            client = clientRepository.save(client);
        }catch (Exception ex){
            throw new SystemException();
        }

        syncClientUser(client);

        return clientMapper.mapEntityToResponse(client);
    }

    // ================= DELETE =================
    public void deleteClientByCompanyIdAndClientId(long companyId, long clientId){

        Client client = findClientByCompanyAndClientId(companyId, clientId);

        try{
            clientRepository.delete(client);
        }catch (Exception ex){
            throw new SystemException();
        }
    }

    private Company findCompanyById(long id){

        Optional<Company> company;

        try{
            company = companyRepository.findById(id);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(company.isEmpty()){
            throw new ResourceFoundException("Company Not Found");
        }

        return company.get();
    }

    private Client findClientById(long id){

        Optional<Client> client;

        try{
            client = clientRepository.findById(id);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(client.isEmpty()){
            throw new ResourceFoundException("Client Not Found");
        }

        return client.get();
    }

    private Client findClientByCompanyAndClientId(long companyId, long clientId){

        Client client = findClientById(clientId);

        if(client.getCompany() == null || client.getCompany().getId() != companyId){
            throw new ResourceFoundException("Client does not belong to this company");
        }

        return client;
    }

    private void syncClientUser(Client client){

        if(client == null || client.getEmailId() == null || client.getEmailId().isBlank()){
            return;
        }

        User user;

        try{
            user = userRepository.findByEmail(client.getEmailId()).orElseGet(User::new);
        }catch (Exception ex){
            throw new SystemException();
        }

        Role role = findRoleByName("CLIENT");

        user.setEmail(client.getEmailId());
        user.setRole(role);
        user.setCompanyId(client.getCompany() != null ? client.getCompany().getId() : null);
        user.setClientId(client.getId());
        user.setEmployeeId(null);

        try{
            userRepository.save(user);
        }catch (Exception ex){
            throw new SystemException();
        }
    }

    private Role findRoleByName(String roleName){

        Optional<Role> role;

        try{
            role = roleRepository.findByName(roleName);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(role.isEmpty()){
            throw new ResourceFoundException(roleName + " Role Not Found");
        }

        return role.get();
    }
}
