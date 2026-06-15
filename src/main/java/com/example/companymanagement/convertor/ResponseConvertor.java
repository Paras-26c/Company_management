package com.example.companymanagement.convertor;

import com.example.companymanagement.response.ErrorResponse;
import com.example.companymanagement.response.Response;
import com.example.companymanagement.response.SuccessResponse;

public class ResponseConvertor {

    public static <T> Response convert(T data){
        return new Response(new SuccessResponse(data));
    }

    public static Response convert(String message){
        return new Response(new ErrorResponse(message));
    }
}
