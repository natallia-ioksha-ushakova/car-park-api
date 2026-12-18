package com.task.carpark.dto;

import java.time.LocalDateTime;

public record ParkingResponse (String vehicleReg, int spaceNumber, LocalDateTime timeIn) {
}
