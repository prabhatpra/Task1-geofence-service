package com.prabhat.geofence.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Zone {

	private String name;
	private double centerLat;
	private double centerLng;
	private double radiusMeters;
}
