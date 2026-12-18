package com.task.carpark.exception;

public class CarAlreadyParkedException extends RuntimeException {

    public CarAlreadyParkedException() {
        super("Vehicle already parked");
    }
}
