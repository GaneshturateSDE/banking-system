package com.bank.customerservice.exceptions;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler  {


    @ExceptionHandler(ResourceNotFoundException.class)
    public Map<String,Object> resourceNotFoundException(ResourceNotFoundException ex){
         return Map.of("error",ex.getMessage());
    }


}
