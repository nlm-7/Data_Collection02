package com.neelam.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DataCollectionsOperationControllerAdvice {

    @ExceptionHandler(Exception.class)
     public ResponseEntity<String>  handleALLExceptions(Exception expection){
        return new ResponseEntity<String>(expection.getMessage(), HttpStatus.BAD_REQUEST);
    }

}
