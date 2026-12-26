package edu.ijse.customerservice.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import edu.ijse.customerservice.dto.CommonResponse;

@ControllerAdvice
public class AppExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(value = {Exception.class})
    public ResponseEntity<CommonResponse> handleServerException(Exception ex, WebRequest webRequest) {
        ex.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new CommonResponse(500, "UNEXPECTED ERROR"));
    }

    @ExceptionHandler(value = {DataIntegrityViolationException.class})
    public ResponseEntity<CommonResponse> handleDataIntegrity(DataIntegrityViolationException ex, WebRequest webRequest) {
        ex.printStackTrace();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new CommonResponse(409, "Duplicate or invalid data (email and contact number must be unique, contact number max 10 characters)"));
    }

    @ExceptionHandler(value = {CustomException.class})
    public ResponseEntity<CommonResponse> handleCustomException(CustomException ex, WebRequest webRequest) {
        ex.printStackTrace();
        return ResponseEntity.status(ex.getStatus()).body(new CommonResponse(ex.getStatus(), ex.getMessage()));
    }

}
