package com.example.companymanagement.controller;

import com.example.companymanagement.convertor.ResponseConvertor;
import com.example.companymanagement.request.EmployeeRequest;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = {
        "http://localhost:5173",
        "https://company-admin-dashboard-mysql.up.railway.app"
})

@RestController
@RequestMapping("api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // ================= ADD EMPLOYEE =================

    @PostMapping("/company/{cId}")
    public ResponseEntity<Response> addEmployee(@PathVariable("cId") long companyId,
                                                @RequestBody EmployeeRequest employeeRequest){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        employeeService.addEmployeeUnderCompany(companyId, employeeRequest)
                ),

                HttpStatus.CREATED
        );
    }

    // ================= GET ALL EMPLOYEES =================

    @GetMapping
    public ResponseEntity<Response> getEmployees(){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        employeeService.getAllEmployees()
                ),

                HttpStatus.OK
        );
    }

    // ================= GET EMPLOYEE BY COMPANY & EMPLOYEE ID =================

    @GetMapping("/company/{cId}/employee/{employeeId}")
    public ResponseEntity<Response> getEmployeeByCompanyIdAndEmployeeId(
            @PathVariable("cId") long companyId,
            @PathVariable("employeeId") long employeeId){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        employeeService.getEmployeeByCompanyAndEmployeeId(companyId, employeeId)
                ),

                HttpStatus.OK
        );
    }

    // ================= UPDATE EMPLOYEE =================

    @PutMapping("/{id}")
    public ResponseEntity<Response> updateEmployee(@PathVariable("id") long employeeId,
                                                   @RequestBody EmployeeRequest employeeRequest){

        return new ResponseEntity<>(

                ResponseConvertor.convert(
                        employeeService.updateEmployeeById(employeeId, employeeRequest)
                ),

                HttpStatus.OK
        );
    }

    // ================= DELETE EMPLOYEE =================

    @DeleteMapping("/company/{cId}/employee/{employeeId}")
    public ResponseEntity<Response> deleteEmployeeById(
            @PathVariable("cId") long companyId,
            @PathVariable("employeeId") long employeeId){

        employeeService.deleteEmployeeByCompanyIdAndEmployeeId(companyId, employeeId);

        return new ResponseEntity<>(

                ResponseConvertor.convert("Employee Deleted Successfully"),

                HttpStatus.OK
        );
    }
}