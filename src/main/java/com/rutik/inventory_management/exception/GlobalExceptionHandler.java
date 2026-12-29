package com.rutik.inventory_management.exception;

import com.rutik.inventory_management.audit.AuditNotFoundException;
import com.rutik.inventory_management.inventory.exception.CapacityExceededException;
import com.rutik.inventory_management.inventory.exception.CapacityUnderFlowException;
import com.rutik.inventory_management.inventory.exception.InventoryException;
import org.apache.coyote.Request;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);//for seeing messages in terminal

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleExceptions(
            Exception e, WebRequest r
    ){
        logger.error("[Error] : ",e);
        ErrorDetails error = new ErrorDetails(
                e.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFoundException(
            ResourceNotFoundException ex,
            WebRequest r
    ){
//        logger.warn("[Error] : ",ex); // it will print the stack and will fill the logs with traces
        logger.warn("Resource not found :{}",ex.getMessage());
        ErrorDetails errorDetails = new ErrorDetails(
                ex.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorDetails);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ErrorDetails> handleDuplicateResourceException(
            DuplicateResourceException ex,
            WebRequest r
    ){
        logger.warn("Duplicate resources :{}",ex.getMessage());
        ErrorDetails errorDetails = new ErrorDetails(
                ex.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorDetails);
    }

    @ExceptionHandler(InventoryException.class)
    public ResponseEntity<ErrorDetails> handleInventoryException(
            InventoryException ex,
            WebRequest r
    ){
        ErrorDetails errorDetails = new ErrorDetails(
                ex.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorDetails);
    }

    @ExceptionHandler({AuditNotFoundException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<ErrorDetails> handleAuditNotFoundException(
            AuditNotFoundException ex,
            WebRequest r
    ){
        ErrorDetails errorDetails = new ErrorDetails(
                ex.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorDetails);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorDetails> handleHttpRequestMethodNotSupportedException(
            HttpRequestMethodNotSupportedException ex,
            WebRequest r
    ){
        ErrorDetails errorDetails = new ErrorDetails(
                ex.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(errorDetails);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorDetails> handleNoResourceFoundException(
            NoResourceFoundException ex,
            WebRequest r
    ){
        logger.warn("Resource not found :{}",ex.getMessage());
        ErrorDetails errorDetails = new ErrorDetails(
                ex.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorDetails);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorDetails> handleDataIntegrityViolationException(
            DataIntegrityViolationException ex,
            WebRequest r
    ){
        logger.warn("Resource not found :{}",ex.getMessage());
        ErrorDetails errorDetails = new ErrorDetails(
                ex.getMessage(),
                r.getDescription(false),
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorDetails);
    }
}
