package com.example.companymanagement.utility;

import com.example.companymanagement.exception.SystemException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule; // ✅ CHANGE: import added
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ObjectMapperUtilis {

    // ✅ CHANGE: JavaTimeModule register kiya LocalDate support ke liye
    private final static ObjectMapper objectMapper =
            new ObjectMapper().registerModule(new JavaTimeModule());

    public static <T> String writeValueAsString(T data){
        try{
            return objectMapper.writeValueAsString(data);
        }catch (Exception exception){
            log.error("Error [ObjectMapperUtilis] [writeValueAsString] :: {} :: {} " ,
                    exception.getMessage() , exception);
            throw new SystemException();
        }
    }

    public static <T> T readValue(String value , Class<T> classToConvert){
        try{
            return objectMapper.readValue(value , classToConvert);
        }catch (Exception exception){
            log.error("Error [ObjectMapperUtilis] [readValue] :: {} :: {} " ,
                    exception.getMessage() , exception);
            throw new SystemException();
        }
    }

}