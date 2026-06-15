package com.example.companymanagement.controller;

import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.request.ClientRequest;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.services.ClientService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://company-admin-dashboard-mysql.up.railway.app"
})
@RestController
@RequestMapping("api/v1/client")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping("/company/{cId}")
    public ResponseEntity<Response> addClient(@PathVariable("cId") long companyId,
                                              @RequestBody ClientRequest clientRequest){
        return new ResponseEntity<>(
                ResponseConvertor.convert(
                        clientService.addClientUnderCompany(companyId,clientRequest)
                ),
                HttpStatus.CREATED
        );
    }

    // THIS IS CHANGE
    @GetMapping
    public ResponseEntity<Response> getClients(HttpServletRequest request){
        return new ResponseEntity<>(
                ResponseConvertor.convert(
                        clientService.getAllClients(request)
                ),
                HttpStatus.OK
        );
    }

    @GetMapping("/company/{cId}/client/{clientId}")
    public ResponseEntity<Response> getClientByCompanyIdAndClientId(@PathVariable("cId") long companyId,
                                                                    @PathVariable("clientId") long clientId){
        return new ResponseEntity<>(
                ResponseConvertor.convert(
                        clientService.getClientByCompanyAndClientId(companyId,clientId)
                ),
                HttpStatus.OK
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> getCompany(@PathVariable("id") long clientId ,
                                               @RequestBody ClientRequest clientRequest){
        return new ResponseEntity<>(
                ResponseConvertor.convert(
                        clientService.updateClientById(clientId,clientRequest)
                ),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/company/{cId}/client/{clientId}")
    public ResponseEntity<Response> deleteCompanyById(@PathVariable("cId") long companyId,
                                                      @PathVariable("clientId") long clientId){
        clientService.deleteClientByCompanyIdAndClientId(companyId, clientId);
        return new ResponseEntity<>(
                ResponseConvertor.convert("Client Deleted Successfully"),
                HttpStatus.OK
        );
    }
}
