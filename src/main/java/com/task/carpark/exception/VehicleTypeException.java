package com.task.carpark.exception;

public class VehicleTypeException extends RuntimeException {
    public VehicleTypeException(int code) {
        super("Unknown vehicle type " + code);
    }
}
