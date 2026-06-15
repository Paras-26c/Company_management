package com.example.companymanagement.controller;

import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.request.FileRequest;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.services.FileService;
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
@RequestMapping("api/v1/file")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    // ================= ADD FILE =================
    // THIS IS CHANGE
    @PostMapping
    public ResponseEntity<Response> addFile(
            @RequestBody FileRequest fileRequest,
            HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        fileService.addFile(fileRequest, request)
                ),

                HttpStatus.CREATED
        );
    }

    // ================= GET ALL FILES =================

    @GetMapping
    public ResponseEntity<Response> getFiles(HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        fileService.getAllFiles(request)
                ),

                HttpStatus.OK
        );
    }

    // ================= GET FILE BY ID =================
    // THIS IS CHANGE
    @GetMapping("/{id}")
    public ResponseEntity<Response> getFileById(
            @PathVariable("id") long fileId,
            HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        fileService.getFileById(fileId, request)
                ),

                HttpStatus.OK
        );
    }

    // ================= DELETE FILE =================
    // THIS IS CHANGE
    @DeleteMapping("/{id}")
    public ResponseEntity<Response> deleteFile(
            @PathVariable("id") long fileId,
            HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        fileService.deleteFile(fileId, request)
                ),

                HttpStatus.OK
        );
    }

    // ================= UPDATE FILE (REUPLOAD) =================
    // THIS IS CHANGE
    @PutMapping("/{id}")
    public ResponseEntity<Response> updateFile(
            @PathVariable("id") long fileId,
            @RequestBody FileRequest fileRequest,
            HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        fileService.updateFile(fileId , fileRequest, request)
                ),

                HttpStatus.OK
        );
    }
}
