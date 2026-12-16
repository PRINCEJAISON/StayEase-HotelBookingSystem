package com.hotelBooking.hotello.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(DataNotFound.class)
    public ResponseEntity<String> handleDataNotFoundException(DataNotFound dnf)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(dnf.getMessage());
    }

    @ExceptionHandler(DataAlreadyExist.class)
    public ResponseEntity<String> handleDataAlreadyExist(DataAlreadyExist dae)
    {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(dae.getMessage());
    }

    @ExceptionHandler(DataMustBeValid.class)
    public ResponseEntity<String> handleDataMustBeValid(DataMustBeValid dmve)
    {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dmve.getMessage());
    }

    @ExceptionHandler(CustomerExceptionInactive.class)
    public ResponseEntity<String> handleCustomerExceptionInactice(CustomerExceptionInactive cmve)
    {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(cmve.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(
            MethodArgumentNotValidException ex)
    {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(errors);
    }
}
