package com.task.carpark.util;

import com.task.carpark.config.VehicleTypeProperties;

import java.math.BigDecimal;
import java.time.Duration;

public class ParkingFeeCalculator {
    public static BigDecimal calculate(VehicleTypeProperties.VehicleConfig vehicleConfig, Duration parkedDuration, int additionalChargeMinutes, int additionalChargePence) {
        long parkedMinutes =  (parkedDuration.toSeconds() + 59)/60; // 61 sec is calculated as 2 minutes
        long pence = parkedMinutes*vehicleConfig.price()
                //additional charge
                + parkedMinutes/additionalChargeMinutes * additionalChargePence;

        return BigDecimal.valueOf(pence, 2);
    }
}
