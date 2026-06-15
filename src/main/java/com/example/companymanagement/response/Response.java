package com.example.companymanagement.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {
    private SuccessResponse successResponse;
    private ErrorResponse errorResponse;

    public Response(SuccessResponse successResponse){
        this.successResponse = successResponse;
    }

    public Response(ErrorResponse errorResponse){
        this.errorResponse = errorResponse;
    }
}
