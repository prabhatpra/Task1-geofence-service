package com.prabhat.geofence.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prabhat.geofence.model.TaxiLocationRequest;
import com.prabhat.geofence.model.TaxiLocationResponse;
import com.prabhat.geofence.service.interfaces.GeofenceService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/taxi")
@Slf4j
public class TaxiLocationController {

    @Autowired
    private GeofenceService geofenceService;
    
    public TaxiLocationController(GeofenceService geofenceService) {
    	this.geofenceService = geofenceService;
    	
    }

    @PostMapping("/update-location")
    public TaxiLocationResponse updateLocation(@RequestBody TaxiLocationRequest request) {
    	log.info("API called for taxi {}", request.getTaxiId());
        return geofenceService.checkTaxiLocation(request);
    }
}
