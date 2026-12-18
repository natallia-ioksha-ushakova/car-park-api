package com.task.carpark.model;

import com.task.carpark.config.VehicleTypeProperties;

import java.time.LocalDateTime;

public record ParkedVehicle (String registrationNumber, VehicleTypeProperties.VehicleConfig vehicleConfig, int spaceNumber, LocalDateTime timeIn) {
}
