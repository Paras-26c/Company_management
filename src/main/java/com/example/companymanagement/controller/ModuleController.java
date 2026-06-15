package com.example.companymanagement.controller;

import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.request.ModuleRequest;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.services.ModuleService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://company-admin-dashboard-mysql.up.railway.app"
})

@RestController
@RequestMapping("api/v1/modules")
@RequiredArgsConstructor
public class ModuleController {

    private final ModuleService moduleService;

    // ================= ADD MODULE =================
    @PostMapping
    public ResponseEntity<Response> addModule(@RequestBody ModuleRequest moduleRequest){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        moduleService.addModule(moduleRequest)
                ),

                HttpStatus.CREATED
        );
    }

    // ================= GET ALL MODULES =================
    @GetMapping
    public ResponseEntity<Response> getModules(){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        moduleService.getAllModules()
                ),

                HttpStatus.OK
        );
    }

    // ================= GET MODULE BY ID =================
    @GetMapping("/{id}")
    public ResponseEntity<Response> getModuleById(@PathVariable("id") long moduleId){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        moduleService.getModuleById(moduleId)
                ),

                HttpStatus.OK
        );
    }

    // ================= UPDATE MODULE =================
    @PutMapping("/{id}")
    public ResponseEntity<Response> updateModule(
            @PathVariable("id") long moduleId,
            @RequestBody ModuleRequest moduleRequest){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        moduleService.updateModuleById(moduleId, moduleRequest)
                ),

                HttpStatus.OK
        );
    }

    // ================= DELETE MODULE =================
    @DeleteMapping("/{id}")
    public ResponseEntity<Response> deleteModule(@PathVariable("id") long moduleId){

        moduleService.deleteModuleById(moduleId);

        return new ResponseEntity<>(

                ResponseConvertor.convert("Module Deleted Successfully"),

                HttpStatus.OK
        );
    }
}