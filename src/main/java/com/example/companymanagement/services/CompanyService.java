package com.example.companymanagement.services;

import com.example.companymanagement.entity.Company;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.CompanyMapper;
import com.example.companymanagement.repository.CompanyRepository;
import com.example.companymanagement.request.CompanyRequest;
import com.example.companymanagement.response.CompanyResponse;
import com.example.companymanagement.utility.ObjectMapperUtilis;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Data
@Service
@RequiredArgsConstructor
@Slf4j
public class CompanyService {

    private final CompanyRepository companyRepository;
    private final CompanyMapper companyMapper;

    // ================= ADD =================
    public CompanyResponse addCompany(CompanyRequest companyRequest){

        log.info("[CompanyService] [addCompany] :: Request :: {}",
                ObjectMapperUtilis.writeValueAsString(companyRequest));

        Company company = companyMapper.mapRequestToEntity(companyRequest);

        try {
            company = companyRepository.save(company);
        }catch (Exception exception){
            throw new SystemException();
        }

        return companyMapper.mapEntityToResponse(company);
    }

    // ================= GET ALL =================
    public List<CompanyResponse> getAllCompany(){

        List<Company> companyList = new LinkedList<>();

        try {
            companyList = companyRepository.findAll();
        }catch (Exception exception){
            throw new SystemException();
        }

        return companyMapper.mapEntitiesToResponses(companyList);
    }

    // ================= GET BY ID =================
    public CompanyResponse getCompanyById(long id){

        log.info("[CompanyService] [getCompanyById] :: id :: {}", id);

        Company company = findByIdFromDb(id);

        return companyMapper.mapEntityToResponse(company);
    }

    // ================= PRIVATE =================
    private Company findByIdFromDb(long id){

        Optional<Company> company;

        try {
            company = companyRepository.findById(id);
        }catch (Exception exception){
            throw new SystemException();
        }

        if(company.isEmpty()){
            throw new ResourceFoundException("Company is Not Present");
        }

        return company.get();
    }

    // ================= UPDATE =================
    public CompanyResponse updateCompanyById(long id , CompanyRequest companyRequest){

        log.info("[CompanyService] [updateCompanyById] :: Id :: {} :: Request :: {}",
                id , ObjectMapperUtilis.writeValueAsString(companyRequest));

        Company company = findByIdFromDb(id);
        companyMapper.updateRequestToEntity(company , companyRequest);

        try {
            companyRepository.save(company);
        }catch (Exception ex){
            throw new SystemException();
        }

        return companyMapper.mapEntityToResponse(company);
    }

    // ================= DELETE =================
    public void deleteById(long id){

        findByIdFromDb(id);

        try {
            companyRepository.deleteById(id);
        }catch (Exception ex){
            throw new SystemException();
        }
    }
}