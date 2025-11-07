package com.example.FileHandPro.ExceptionHAndling;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public Map<String, Object> ResourceHandling(ResourceNotFoundException ex) {

        HashMap<String, Object> error = new HashMap<>();

        error.put("Timestamp", LocalTime.now());
        error.put("Code", HttpStatus.NOT_FOUND);
        error.put("message", HttpStatus.valueOf(404));

        return error;

    }

    @ExceptionHandler(UnableToDelete.class)
    public Map<String, Object> deleteExceptionHandling(UnableToDelete ex) {

        HashMap<String, Object> error = new HashMap<>();

        error.put("Timestamp", LocalTime.now());
        error.put("Code", HttpStatus.BAD_REQUEST);
        error.put("message", HttpStatus.valueOf(401));

        return error;


    }
}
