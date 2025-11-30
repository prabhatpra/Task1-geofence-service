package com.prabhat.geofence.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.prabhat.geofence.model.TaxiLocationResponse;

import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(GeofenceException.class)
    public ResponseEntity<TaxiLocationResponse> handleGeofenceException(GeofenceException ex) {
        log.error("GeofenceException: {}", ex.getMessage());
        TaxiLocationResponse response = new TaxiLocationResponse(
                "UNKNOWN",  
                "ERROR",
                ex.getMessage()
        );
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<TaxiLocationResponse> handleGeneralException(Exception ex) {
        log.error("Unexpected exception: {}", ex.getMessage(), ex);
        TaxiLocationResponse response = new TaxiLocationResponse(
                "UNKNOWN",
                "ERROR",
                "Something went wrong! Please try again later."
        );
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
