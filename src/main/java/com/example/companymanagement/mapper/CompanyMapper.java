package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Company;
import com.example.companymanagement.request.CompanyRequest;
import com.example.companymanagement.response.CompanyResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class CompanyMapper {

    public Company mapRequestToEntity(CompanyRequest companyRequest){
        return updateRequestToEntity(null , companyRequest);
    }

    public Company updateRequestToEntity(Company company, CompanyRequest companyRequest){
        if(Objects.isNull(company)){
            company = new Company();
        }

        if(Objects.nonNull(companyRequest)){
            company.setName(companyRequest.getName());
        }

        return company;
    }

    public CompanyResponse mapEntityToResponse(Company company){
        return updateEntityToResponse(null , company);
    }

    public CompanyResponse updateEntityToResponse(CompanyResponse companyResponse ,Company company){
        if(Objects.isNull(companyResponse)){
            companyResponse = new CompanyResponse();
        }
        if(Objects.nonNull(company)){
            companyResponse.setCompanyName(company.getName());
            companyResponse.setId(company.getId());
        }

        return companyResponse;
    }

    public List<CompanyResponse> mapEntitiesToResponses(List<Company> companyList){
        return updateEntitiesToResponses(null , companyList);
    }

    public List<CompanyResponse> updateEntitiesToResponses(List<CompanyResponse> companyResponses ,
                                                           List<Company> companyList){

        if(Objects.isNull(companyResponses)){
            companyResponses = new LinkedList<>();
        }

        if(Objects.nonNull(companyList)){
            for (Company company : companyList){
                companyResponses.add(mapEntityToResponse(company));
            }
        }

        return companyResponses;
    }
}
