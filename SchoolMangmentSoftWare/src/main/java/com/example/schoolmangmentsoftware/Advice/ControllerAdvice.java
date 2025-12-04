package com.example.schoolmangmentsoftware.Advice;

import com.example.schoolmangmentsoftware.apiresponse.ApiException;
import com.example.schoolmangmentsoftware.apiresponse.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

@org.springframework.web.bind.annotation.ControllerAdvice
public class ControllerAdvice {
@ExceptionHandler(ApiException.class)
    public ResponseEntity<?>ApiException(ApiException apiException){
        String message = apiException.getMessage();
        return ResponseEntity.status(400).body(new ApiResponse(message));

    }
}
