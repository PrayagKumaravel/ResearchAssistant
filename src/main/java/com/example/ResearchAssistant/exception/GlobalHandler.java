package com.example.ResearchAssistant.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalHandler {
    
    @ExceptionHandler(exception = UnknownOperation.class)
    public ResponseEntity<String> UnknownOperationExceptionHandler(String message){
        return new ResponseEntity<>(message,HttpStatus.NOT_FOUND);
    }
}
