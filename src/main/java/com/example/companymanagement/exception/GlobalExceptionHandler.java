package com.example.companymanagement.exception;

import com.example.companymanagement.response.ErrorResponse;
import com.example.companymanagement.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceFoundException.class)
    public ResponseEntity<Response> handle(ResourceFoundException ex) {
        ErrorResponse error = new ErrorResponse(ex.getMessage());

        return new ResponseEntity<>(
                new Response(error),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler(SystemException.class)
    public ResponseEntity<Response> handle(SystemException ex) {
        ErrorResponse error = new ErrorResponse(ex.getMessage());

        return new ResponseEntity<>(
                new Response(error),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(ResouceNotFoundException.class)
    public ResponseEntity<Response> handle(ResouceNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(ex.getMessage());

        return new ResponseEntity<>(
                new Response(error),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Response> handle(Exception ex) {
        log.error("Error [GlobalExceptionHandler] [handle] :: {} :: {}  " , ex.getMessage() , ex);
        ErrorResponse error = new ErrorResponse(ex.getMessage());

        return new ResponseEntity<>(
                new Response(error),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

}
