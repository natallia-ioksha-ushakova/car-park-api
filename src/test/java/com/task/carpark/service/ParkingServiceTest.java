package com.task.carpark.service;

import com.task.carpark.config.AdditionalChangeProperties;
import com.task.carpark.config.VehicleTypeProperties;
import com.task.carpark.model.Bill;
import com.task.carpark.model.ParkedVehicle;
import com.task.carpark.storage.CarParkStorage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ParkingServiceTest {

    @Mock
    private CarParkStorage carParkStorage;
    private ParkingService parkingService;
    private final VehicleTypeProperties.VehicleConfig vechicleConfig = new VehicleTypeProperties.VehicleConfig("SMALL", 10);
    private final LocalDateTime timeIn = LocalDateTime.of(2026, 12, 18, 10, 0, 0);
    private final LocalDateTime timeOut = timeIn.plusMinutes(10);

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(timeOut.toInstant(ZoneOffset.UTC), ZoneOffset.UTC);
        AdditionalChangeProperties additionalChangeProperties = new AdditionalChangeProperties(5, 100);

        VehicleTypeProperties vehicleTypeProperties = new VehicleTypeProperties(Map.of(1, vechicleConfig));

        parkingService = new ParkingService(
                carParkStorage,
                clock,
                additionalChangeProperties,
                vehicleTypeProperties
        );
    }

    @Test
    void park() {
    }

    @Test
    void billShouldReturnCorrectBill() {
        String registrationNumber = "abc 12";
        String normalisedRegistrationNumber = "ABC12";
        int spaceNumber = 1;

        ParkedVehicle parkedVehicle = new ParkedVehicle(normalisedRegistrationNumber, vechicleConfig, spaceNumber, timeIn);
        when(carParkStorage.leave(normalisedRegistrationNumber)).thenReturn(parkedVehicle);

        Bill bill = parkingService.bill(registrationNumber);

        assertAll(
                () -> assertNotNull(bill.billId()),
                () -> assertFalse(bill.billId().isBlank()),
                () -> assertEquals(normalisedRegistrationNumber, bill.vehicleReg()),
                () -> assertEquals(new BigDecimal("3.00"), bill.vehicleCharge()),
                () -> assertEquals(timeIn, bill.timeIn()),
                () -> assertEquals(timeOut, bill.timeOut())
        );

        verify(carParkStorage).leave(normalisedRegistrationNumber);
        verifyNoMoreInteractions(carParkStorage);
    }

    @Test
    void getParkingAvailability() {
    }
}