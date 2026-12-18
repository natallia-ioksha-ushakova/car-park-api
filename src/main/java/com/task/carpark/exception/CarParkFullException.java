package com.task.carpark.exception;

public class CarParkFullException extends RuntimeException{
    public CarParkFullException() {
        super("Parking is full");
    }
}
