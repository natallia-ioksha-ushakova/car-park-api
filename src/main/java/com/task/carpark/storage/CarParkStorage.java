package com.task.carpark.storage;

import com.task.carpark.config.VehicleTypeProperties;
import com.task.carpark.exception.CarAlreadyParkedException;
import com.task.carpark.exception.CarParkFullException;
import com.task.carpark.exception.VehicleNotFoundException;
import com.task.carpark.model.ParkedVehicle;
import com.task.carpark.model.ParkingAvailability;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CarParkStorage {
    private final Map<String, ParkedVehicle>  vehicleMap = new ConcurrentHashMap<>();
    private final ParkedVehicle[] spaces;

    public CarParkStorage(@Value("${car.park.spaces}") int carParkSize) {
        if(carParkSize < 1) {
            throw new IllegalArgumentException("Car park must have at least one space");
        }
        spaces = new ParkedVehicle[carParkSize];
    }

    public synchronized ParkedVehicle park(String registrationNumber, VehicleTypeProperties.VehicleConfig vehicleConfig , LocalDateTime localDateTime) {
        if(vehicleMap.containsKey(registrationNumber)) {
            throw new CarAlreadyParkedException();
        }
        for(int i = 0; i < spaces.length; i++) {
            if(spaces[i] == null) {
                ParkedVehicle vehicle = new ParkedVehicle(registrationNumber, vehicleConfig, i +1, localDateTime);
                spaces[i] = vehicle;
                vehicleMap.put(registrationNumber, vehicle);
                return  vehicle;
            }
        }
        throw new CarParkFullException();
    }

    public synchronized ParkedVehicle leave(String registrationNumber) {
        ParkedVehicle parkedVehicle = vehicleMap.remove(registrationNumber);
        if(parkedVehicle == null) {
            throw new VehicleNotFoundException();
        }
        spaces[parkedVehicle.spaceNumber() - 1] = null;
        return parkedVehicle;
    }

    public synchronized ParkingAvailability getParkingAvailability() {
        return new ParkingAvailability(spaces.length - vehicleMap.size(), vehicleMap.size());
    }
}
