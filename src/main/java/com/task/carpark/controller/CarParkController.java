package com.task.carpark.controller;

import com.task.carpark.dto.BillRequest;
import com.task.carpark.dto.ParkingRequest;
import com.task.carpark.dto.ParkingResponse;
import com.task.carpark.model.Bill;
import com.task.carpark.model.ParkedVehicle;
import com.task.carpark.model.ParkingAvailability;
import com.task.carpark.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parking")
@RequiredArgsConstructor
public class CarParkController {

    private final ParkingService parkingService;

    @GetMapping
    public ParkingAvailability getSpaces() {
        return parkingService.getParkingAvailability();
    }

    @PostMapping
    public ParkingResponse park(@RequestBody ParkingRequest parkingRequest) {
        ParkedVehicle parkedVehicle = parkingService.park(parkingRequest.vehicleReg(), parkingRequest.vehicleType());
        return new ParkingResponse(parkedVehicle.registrationNumber(), parkedVehicle.spaceNumber(), parkedVehicle.timeIn());
    }

    @PostMapping("/bill")
    public Bill bill(@RequestBody BillRequest billRequest) {
        return parkingService.bill(billRequest.vehicleReg());
    }
}
