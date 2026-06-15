package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Client;
import com.example.companymanagement.request.ClientRequest;
import com.example.companymanagement.response.ClientResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class ClientMapper {
    public Client mapRequestToEntity(ClientRequest clientRequest) {
        return updateRequestToEntity(null, clientRequest);
    }

    public Client updateRequestToEntity(Client client,ClientRequest clientRequest)
    {
        if(Objects.isNull(client))
        {
            client=new Client();
        }
        if(Objects.nonNull(client))
        {
            client.setName(clientRequest.getName());
            client.setEmailId(clientRequest.getEmailId());
            client.setMobileNo(clientRequest.getMobileNo());

        }
        return client;
    }

    public ClientResponse mapEntityToResponse(Client client) {
        return updateEntityToResponse(null, client);
    }
    public ClientResponse updateEntityToResponse(ClientResponse clientResponse, Client client) {

        if (Objects.isNull(clientResponse)) {
            clientResponse = new ClientResponse();
        }

        if (Objects.nonNull(client)) {
            clientResponse.setId(client.getId());
            clientResponse.setName(client.getName());
            clientResponse.setEmailId(client.getEmailId());
            clientResponse.setMobileNo(client.getMobileNo());
            clientResponse.setCompanyId(client.getCompany().getId());
            //clientResponse.setCompanyName(client.getCompany().getName());
        }

        return clientResponse;
    }
    public List<ClientResponse> mapEntitiesToResponses(List<Client> clientList) {
        return updateEntitiesToResponses(null, clientList);
    }
    public List<ClientResponse> updateEntitiesToResponses(List<ClientResponse> clientResponses,
                                                          List<Client> clientList) {

        if (Objects.isNull(clientResponses)) {
            clientResponses = new LinkedList<>();
        }
        if (Objects.nonNull(clientList)) {
            for (Client client : clientList) {
                clientResponses.add(mapEntityToResponse(client));
            }
        }
        return clientResponses;


    }
}
