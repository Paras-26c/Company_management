package com.example.companymanagement.controller;

import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.request.ClientFileMappingRequest;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.services.ClientFileMappingService;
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
@RequestMapping("api/v1/file-mapping")
@RequiredArgsConstructor
public class ClientFileMappingController {

    private final ClientFileMappingService clientFileMappingService;

    // ================= ADD MAPPING =================
    @PostMapping
    public ResponseEntity<Response> addMapping(
            @RequestBody ClientFileMappingRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        clientFileMappingService.addMapping(request)
                ),

                HttpStatus.CREATED
        );
    }

    // ================= GET ALL MAPPINGS =================
    // THIS IS CHANGE
    @GetMapping
    public ResponseEntity<Response> getMappings(HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        clientFileMappingService.getAllMappings(request)
                ),

                HttpStatus.OK
        );
    }

    // ================= GET MAPPING BY ID =================
    // THIS IS CHANGE
    @GetMapping("/{id}")
    public ResponseEntity<Response> getMappingById(
            @PathVariable("id") long mappingId,
            HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        clientFileMappingService.getMappingById(mappingId, request)
                ),

                HttpStatus.OK
        );
    }
}
