package com.example.companymanagement.mapper;

import com.example.companymanagement.entity.Employee;
import com.example.companymanagement.request.EmployeeRequest;
import com.example.companymanagement.response.EmployeeResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

@Component
public class EmployeeMapper {

    public Employee mapRequestToEntity(EmployeeRequest employeeRequest) {
        return updateRequestToEntity(null, employeeRequest);
    }

    public Employee updateRequestToEntity(Employee employee, EmployeeRequest employeeRequest) {

        if (Objects.isNull(employee)) {
            employee = new Employee();
        }

        if (Objects.nonNull(employeeRequest)) {
            employee.setFullName(employeeRequest.getFullName());
            employee.setEmail(employeeRequest.getEmail());
            employee.setPhoneNumber(employeeRequest.getPhoneNumber());
            employee.setDesignation(employeeRequest.getDesignation());
            employee.setDepartment(employeeRequest.getDepartment());
            employee.setJoinDate(employeeRequest.getJoinDate());
        }

        return employee;
    }

    public EmployeeResponse mapEntityToResponse(Employee employee) {
        return updateEntityToResponse(null, employee);
    }

    public EmployeeResponse updateEntityToResponse(EmployeeResponse employeeResponse, Employee employee) {

        if (Objects.isNull(employeeResponse)) {
            employeeResponse = new EmployeeResponse();
        }

        if (Objects.nonNull(employee)) {
            employeeResponse.setId(employee.getId());
            employeeResponse.setFullName(employee.getFullName());
            employeeResponse.setEmail(employee.getEmail());
            employeeResponse.setPhoneNumber(employee.getPhoneNumber());
            employeeResponse.setDesignation(employee.getDesignation());
            employeeResponse.setDepartment(employee.getDepartment());
            employeeResponse.setJoinDate(employee.getJoinDate());
            employeeResponse.setCompanyId(employee.getCompany().getId());
        }

        return employeeResponse;
    }

    public List<EmployeeResponse> mapEntitiesToResponses(List<Employee> employeeList) {
        return updateEntitiesToResponses(null, employeeList);
    }

    public List<EmployeeResponse> updateEntitiesToResponses(List<EmployeeResponse> employeeResponses,
                                                            List<Employee> employeeList) {

        if (Objects.isNull(employeeResponses)) {
            employeeResponses = new LinkedList<>();
        }

        if (Objects.nonNull(employeeList)) {
            for (Employee employee : employeeList) {
                employeeResponses.add(mapEntityToResponse(employee));
            }
        }

        return employeeResponses;
    }
}