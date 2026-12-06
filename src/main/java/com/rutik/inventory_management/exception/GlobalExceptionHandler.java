package com.rutik.inventory_management.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);//for seeing messages in terminal

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleExceptions(
            Exception e, WebRequest r
    ){
        logger.warn("[Error] : ",e);
        ErrorDetails error = new ErrorDetails(
                e.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
