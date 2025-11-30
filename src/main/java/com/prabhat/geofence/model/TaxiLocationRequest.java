package com.prabhat.geofence.model;

import lombok.Data;

@Data
public class TaxiLocationRequest {

	private String taxiId;
	private double lat;
	private double lng;
	private String timestamp;
}
