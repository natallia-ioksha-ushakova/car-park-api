package com.task.carpark.service;

import com.task.carpark.config.AdditionalChangeProperties;
import com.task.carpark.config.VehicleTypeProperties;
import com.task.carpark.exception.VehicleTypeException;
import com.task.carpark.model.Bill;
import com.task.carpark.model.ParkedVehicle;
import com.task.carpark.model.ParkingAvailability;
import com.task.carpark.storage.CarParkStorage;
import com.task.carpark.util.ParkingFeeCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ParkingService {
    private final CarParkStorage carParkStorage;
    private final Clock clock;
    private final AdditionalChangeProperties additionalChangeProperties;
    private final VehicleTypeProperties vehicleTypeProperties;

    public ParkedVehicle park(String registrationNumber, int vehicleCode) {
        VehicleTypeProperties.VehicleConfig vehicleConfig = vehicleTypeProperties.getTypes().get(vehicleCode);
        if(vehicleConfig == null) {
            throw new VehicleTypeException(vehicleCode);
        }

        return carParkStorage.park(normalise(registrationNumber), vehicleConfig, now());
    }

    public Bill bill(String registrationNumber) {
        ParkedVehicle parkedVehicle = carParkStorage.leave(normalise(registrationNumber));
        LocalDateTime timeOut = now();
        BigDecimal charge = ParkingFeeCalculator.calculate(
                parkedVehicle.vehicleConfig()
                , Duration.between(parkedVehicle.timeIn(), timeOut)
                , additionalChangeProperties.minutes()
                , additionalChangeProperties.pence());
        return new Bill(UUID.randomUUID().toString(), parkedVehicle.registrationNumber(), charge, parkedVehicle.timeIn(), timeOut);
    }

    public ParkingAvailability getParkingAvailability() {
        return carParkStorage.getParkingAvailability();
    }

    private LocalDateTime now() {
        return LocalDateTime.now(clock).truncatedTo(ChronoUnit.SECONDS);
    }

    private String normalise(String registrationNumber) {
        return registrationNumber.replaceAll("\\s", "").toUpperCase();
    }
}
