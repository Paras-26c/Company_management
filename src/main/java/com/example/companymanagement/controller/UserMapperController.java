package com.example.companymanagement.controller;

import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.request.UserMapperRequest;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.services.UserMapperService;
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
@RequestMapping("api/v1/user-mappers")
@RequiredArgsConstructor
public class UserMapperController {

    private final UserMapperService userMapperService;

    @PostMapping
    public ResponseEntity<Response> addMapping(@RequestBody UserMapperRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        userMapperService.addMapping(request)
                ),

                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<Response> getMappings(){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        userMapperService.getAllMappings()
                ),

                HttpStatus.OK
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getMappingById(@PathVariable("id") long mappingId){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        userMapperService.getMappingById(mappingId)
                ),

                HttpStatus.OK
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Response> getMappingsByUserId(@PathVariable("userId") Long userId){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        userMapperService.getMappingsByUserId(userId)
                ),

                HttpStatus.OK
        );
    }

    @GetMapping("/me")
    public ResponseEntity<Response> getMyMappings(HttpServletRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        userMapperService.getLoggedInUserMappings(request)
                ),

                HttpStatus.OK
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> updateMapping(
            @PathVariable("id") long mappingId,
            @RequestBody UserMapperRequest request){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        userMapperService.updateMappingById(mappingId, request)
                ),

                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response> deleteMapping(@PathVariable("id") long mappingId){

        userMapperService.deleteMappingById(mappingId);

        return new ResponseEntity<>(

                ResponseConvertor.convert("User Mapping Deleted Successfully"),

                HttpStatus.OK
        );
    }
}
