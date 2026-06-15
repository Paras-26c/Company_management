package com.example.companymanagement.services;

import com.example.companymanagement.entity.Company;
import com.example.companymanagement.entity.Employee;
import com.example.companymanagement.entity.Role;
import com.example.companymanagement.entity.User;
import com.example.companymanagement.exception.ResourceFoundException;
import com.example.companymanagement.exception.SystemException;
import com.example.companymanagement.mapper.EmployeeMapper;
import com.example.companymanagement.repository.CompanyRepository;
import com.example.companymanagement.repository.EmployeeRepository;
import com.example.companymanagement.repository.RoleRepository;
import com.example.companymanagement.repository.UserRepository;
import com.example.companymanagement.request.EmployeeRequest;
import com.example.companymanagement.response.EmployeeResponse;
import com.example.companymanagement.utility.ObjectMapperUtilis;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final CompanyRepository companyRepository;
    private final EmployeeMapper employeeMapper;

    // THIS IS CHANGE
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    // ================= ADD =================
    public EmployeeResponse addEmployeeUnderCompany(long companyId, EmployeeRequest employeeRequest){

        log.info("[EmployeeService] [addEmployeeUnderCompany] :: companyId :: {} :: Request :: {}",
                companyId,
                ObjectMapperUtilis.writeValueAsString(employeeRequest));

        Company company = findCompanyById(companyId);

        Employee employee = employeeMapper.mapRequestToEntity(employeeRequest);
        employee.setCompany(company);

        try{
            employee = employeeRepository.save(employee);
        }catch (Exception ex){
            throw new SystemException();
        }

        // THIS IS CHANGE
        syncEmployeeUser(employee);

        return employeeMapper.mapEntityToResponse(employee);
    }

    // ================= GET ALL =================
    public List<EmployeeResponse> getAllEmployees(){

        List<Employee> employeeList = new LinkedList<>();

        try{
            employeeList = employeeRepository.findAll();
        }catch (Exception ex){
            throw new SystemException();
        }

        return employeeMapper.mapEntitiesToResponses(employeeList);
    }

    // ================= GET BY COMPANY + ID =================
    public EmployeeResponse getEmployeeByCompanyAndEmployeeId(long companyId, long employeeId){

        log.info("CompanyId :: {} :: EmployeeId :: {}", companyId, employeeId);

        Employee employee = findEmployeeByCompanyAndEmployeeId(companyId, employeeId);

        return employeeMapper.mapEntityToResponse(employee);
    }

    // ================= UPDATE =================
    public EmployeeResponse updateEmployeeById(long employeeId, EmployeeRequest employeeRequest){

        log.info("EmployeeId :: {} :: Request :: {}",
                employeeId,
                ObjectMapperUtilis.writeValueAsString(employeeRequest));

        Employee employee = findEmployeeById(employeeId);

        employeeMapper.updateRequestToEntity(employee, employeeRequest);

        try{
            employee = employeeRepository.save(employee);
        }catch (Exception ex){
            throw new SystemException();
        }

        // THIS IS CHANGE
        syncEmployeeUser(employee);

        return employeeMapper.mapEntityToResponse(employee);
    }

    // ================= DELETE =================
    public void deleteEmployeeByCompanyIdAndEmployeeId(long companyId, long employeeId){

        Employee employee = findEmployeeByCompanyAndEmployeeId(companyId, employeeId);

        try{
            employeeRepository.delete(employee);
        }catch (Exception ex){
            throw new SystemException();
        }

    }

    // ================= PRIVATE METHODS =================

    private Company findCompanyById(long id){

        Optional<Company> company;

        try{
            company = companyRepository.findById(id);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(company.isEmpty()){
            throw new ResourceFoundException("Company Not Found");
        }

        return company.get();
    }

    private Employee findEmployeeById(long id){

        Optional<Employee> employee;

        try{
            employee = employeeRepository.findById(id);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(employee.isEmpty()){
            throw new ResourceFoundException("Employee Not Found");
        }

        return employee.get();
    }

    private Employee findEmployeeByCompanyAndEmployeeId(long companyId, long employeeId){

        Employee employee = findEmployeeById(employeeId);

        if(employee.getCompany() == null || employee.getCompany().getId() != companyId){
            throw new ResourceFoundException("Employee does not belong to this company");
        }

        return employee;
    }

    // THIS IS CHANGE
    private void syncEmployeeUser(Employee employee){

        if(employee == null || employee.getEmail() == null || employee.getEmail().isBlank()){
            return;
        }

        User user;

        try{
            user = userRepository.findByEmail(employee.getEmail()).orElseGet(User::new);
        }catch (Exception ex){
            throw new SystemException();
        }

        Role role = findRoleByName("EMPLOYEE");

        user.setEmail(employee.getEmail());
        user.setRole(role);
        user.setCompanyId(employee.getCompany() != null ? employee.getCompany().getId() : null);
        user.setClientId(null);
        user.setEmployeeId(employee.getId());

        try{
            userRepository.save(user);
        }catch (Exception ex){
            throw new SystemException();
        }
    }

    // THIS IS CHANGE
    private Role findRoleByName(String roleName){

        Optional<Role> role;

        try{
            role = roleRepository.findByName(roleName);
        }catch (Exception ex){
            throw new SystemException();
        }

        if(role.isEmpty()){
            throw new ResourceFoundException(roleName + " Role Not Found");
        }

        return role.get();
    }
}
