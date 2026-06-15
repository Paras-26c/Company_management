package com.example.companymanagement.controller;

import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.request.PermissionRequest;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.services.PermissionService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://company-admin-dashboard-mysql.up.railway.app"
})

@RestController
@RequestMapping("api/v1/permissions")
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionService permissionService;

    // ================= ADD PERMISSION =================
    @PostMapping
    public ResponseEntity<Response> addPermission(@RequestBody PermissionRequest permissionRequest){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        permissionService.addPermission(permissionRequest)
                ),

                HttpStatus.CREATED
        );
    }

    // ================= GET ALL PERMISSIONS =================
    @GetMapping
    public ResponseEntity<Response> getPermissions(){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        permissionService.getAllPermissions()
                ),

                HttpStatus.OK
        );
    }

    // ================= GET PERMISSION BY ID =================
    @GetMapping("/{id}")
    public ResponseEntity<Response> getPermissionById(@PathVariable("id") long permissionId){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        permissionService.getPermissionById(permissionId)
                ),

                HttpStatus.OK
        );
    }

    // ================= UPDATE PERMISSION =================
    @PutMapping("/{id}")
    public ResponseEntity<Response> updatePermission(
            @PathVariable("id") long permissionId,
            @RequestBody PermissionRequest permissionRequest){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        permissionService.updatePermissionById(permissionId, permissionRequest)
                ),

                HttpStatus.OK
        );
    }

    // ================= DELETE PERMISSION =================
    @DeleteMapping("/{id}")
    public ResponseEntity<Response> deletePermission(@PathVariable("id") long permissionId){

        permissionService.deletePermissionById(permissionId);

        return new ResponseEntity<>(

                ResponseConvertor.convert("Permission Deleted Successfully"),

                HttpStatus.OK
        );
    }
}