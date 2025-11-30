package com.prabhat.geofence.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TaxiLocationResponse {

	private String taxiId;
	private String status;
	private String message;
}
