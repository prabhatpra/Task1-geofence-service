#  Geofence Event Processing service

This Service is built to track taxis in real-time as they move across predefined geographic zones. It detects when vehicles enter or exit these zones based on GPS coordinates received via HTTP requests.


# Requirements Addressed:-

  - Accept location events via HTTP endpoint
     The service exposes a REST API:
      -  http://localhost:8080/api/taxi/update-location
      
      
  - Detect and report when vehicles enter or exit zones
    -  The service checks incoming GPS coordinates against predefined circular zones and reports the status: INSIDE, OUTSIDE, OR ERROR. 
    
  - Query current zone status for a vehicle    
     -   Each location update request returns the current zone status of the taxi.
     
     
# Technologies and Dependency Used:-
      
   - Java 17
   - Spring Boot
   - Maven
   - SLF4J
   - Lombok     
   - DevTool
   - Spring-web
    
    
# Project Assumptions:- 
   - Zones are circular with a fixed center latitude/longitude and radius in meters.
   
   
   - Each taxi has a unique ID(taxiId).
   
   
   - Location coordinates are in decimal degrees.
   
   
   - Missing or invalid coordinates result in an ERROR response.
   
    
   - Only the latest taxi location is considered for zone detection
   
   
# Design Decisions:- 

  - Controller-Service Layer: TaxiLocationController receives requests and delegates to GeofenceServiceImpl for processing.
  
  - Zones Configuration: Zones are initialized in memory in GeofenceServiceImpl.
  
  - Distance Calculation: Haversine formula is used for accuracy over small distances.
  
  - Exception Handling: Custom GeofenceException and GlobalExceptionHandler provide clear error responses.
  
  - Logging: All critical events, warnings, and error are logged for operational awareness.
  
  - Scalability Consideration: Service can be extended with database storage or Kafka for high-frequency GPS updates.
  
  
# API Endpoints:-

   - URL:  /api/taxi/update-location
   - method: POST
   - Request Body: 
         - {
              -  "taxiId": "TX123",
              -  "lat": 28.6139,
              -  "lng": 77.2090,
              - "timestamp": "2025-11-30T10:00:00Z"
        -  }       
    
    
   - Response Body: 
          - {
              - "taxiId": "TX123",
              - "status": "INSIDE",
              - "message": "Taxi is inside Airport Zone"
        -  }        
    
    
# Improvements if Given More Time:-

   - Persist taxi location events in a database for historical tracking.

   - Add real-time streaming support using Kafka or WebSockets.

   - Support polygonal zones for more complex geofencing.

   - Implement authentication for API access.

   - Add unit and integration tests for full coverage.

   - Optimize distance calculation for large-scale taxi fleets.
   
   
# Create By:- 
   
   - Prabhat Prajapati
   - Email: prabhatprajapati01@gmail.com   
    