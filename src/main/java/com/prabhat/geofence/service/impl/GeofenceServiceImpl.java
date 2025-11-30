package com.prabhat.geofence.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.prabhat.geofence.exception.GeofenceException;
import com.prabhat.geofence.model.TaxiLocationRequest;
import com.prabhat.geofence.model.TaxiLocationResponse;
import com.prabhat.geofence.model.Zone;
import com.prabhat.geofence.service.interfaces.GeofenceService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class GeofenceServiceImpl implements GeofenceService {

    private final List<Zone> zones = new ArrayList<>();

    public GeofenceServiceImpl() {
    	zones.add(new Zone("Airport Zone", 28.6139, 77.2090, 50));     
    	zones.add(new Zone("City Zone", 28.6200, 77.2000, 100));
    	zones.add(new Zone("Railway Station", 28.6345, 77.2190, 80));
    	zones.add(new Zone("Business District", 28.6150, 77.2300, 120));

    }

    @Override
    public TaxiLocationResponse checkTaxiLocation(TaxiLocationRequest request) {
        log.info("Received location update for taxi: {}", request.getTaxiId());

     
        if (request == null) {
            throw new GeofenceException("Taxi location request cannot be null");
        }

        if (request.getTaxiId() == null || request.getTaxiId().isEmpty()) {
            throw new GeofenceException("Taxi ID is required");
        }

        
        if (request.getLat() == 0 || request.getLng() == 0) {
            log.warn("Location missing for taxi: {}", request.getTaxiId());
            return new TaxiLocationResponse(
                    request.getTaxiId(),
                    "ERROR",
                    "Location missing"
            );
        }

        
        if (Double.isNaN(request.getLat()) || Double.isNaN(request.getLng())) {
            throw new GeofenceException("Invalid coordinates for taxi: " + request.getTaxiId());
        }

       
        for (Zone zone : zones) {
            double distance = calculateDistance(
                    request.getLat(),
                    request.getLng(),
                    zone.getCenterLat(),
                    zone.getCenterLng()
            );

            log.debug("Distance from {} zone: {} meters", zone.getName(), distance);

            if (distance <= zone.getRadiusMeters()) {
                log.info("Taxi {} is INSIDE zone: {}", request.getTaxiId(), zone.getName());
                return new TaxiLocationResponse(
                        request.getTaxiId(),
                        "INSIDE",
                        "Taxi is inside " + zone.getName()
                );
            }
        }

        log.info("Taxi {} is OUTSIDE all zones", request.getTaxiId());
        return new TaxiLocationResponse(
                request.getTaxiId(),
                "OUTSIDE",
                "Taxi is outside all zones"
        );
    }

    
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        if (Double.isNaN(lat1) || Double.isNaN(lon1) || Double.isNaN(lat2) || Double.isNaN(lon2)) {
            throw new GeofenceException("Invalid coordinates provided");
        }

        double R = 6371000;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}
