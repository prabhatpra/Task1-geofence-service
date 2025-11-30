package com.prabhat.geofence.service.interfaces;

import com.prabhat.geofence.model.TaxiLocationRequest;
import com.prabhat.geofence.model.TaxiLocationResponse;

public interface GeofenceService {

   TaxiLocationResponse checkTaxiLocation(TaxiLocationRequest request);
}
