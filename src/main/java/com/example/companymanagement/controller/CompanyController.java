package com.example.companymanagement.controller;
import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.entity.Company;
import com.example.companymanagement.repository.CompanyRepository;
import com.example.companymanagement.request.CompanyRequest;
import com.example.companymanagement.response.CompanyResponse;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.response.SuccessResponse;
import com.example.companymanagement.services.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://company-admin-dashboard-mysql.up.railway.app"
})

@RestController
@RequestMapping("api/v1/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping
    public ResponseEntity<Response> addCompany(@RequestBody CompanyRequest companyRequest){
        return new ResponseEntity<>(
                ResponseConvertor.convert(companyService.addCompany(companyRequest)),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<Response> getCompany(){
        return new ResponseEntity<>(
                ResponseConvertor.convert(companyService.getAllCompany()),
                HttpStatus.OK
        );
    }

    @GetMapping("/cId/{id}")
    public ResponseEntity<Response> getCompany(@PathVariable("id") long companyId){
        return new ResponseEntity<>(
                ResponseConvertor.convert(companyService.getCompanyById(companyId)),
                HttpStatus.OK
        );
    }

    @PutMapping("/cId/{id}")
    public ResponseEntity<Response> getCompany(@PathVariable("id") long companyId , @RequestBody CompanyRequest companyRequest){
        return new ResponseEntity<>(
                ResponseConvertor.convert(companyService.updateCompanyById(companyId , companyRequest)),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/cId/{id}")
    public ResponseEntity<Response> deleteCompanyById(@PathVariable("id") long companyId ){
        companyService.deleteById(companyId);
        return new ResponseEntity<>(
                ResponseConvertor.convert("Company Deleted Successfully"),
                HttpStatus.OK
        );
    }

}

