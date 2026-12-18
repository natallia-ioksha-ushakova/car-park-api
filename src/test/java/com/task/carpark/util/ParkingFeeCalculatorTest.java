package com.task.carpark.util;

import com.task.carpark.config.VehicleTypeProperties;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ParkingFeeCalculatorTest {

    static Stream<Arguments> vehicleConfigProvider() {
        return Stream.of(
                Arguments.of(new VehicleTypeProperties.VehicleConfig("SMALL", 10), 0, "0.00", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("SMALL", 10), 1, "0.10", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("SMALL", 10), 60, "0.10", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("SMALL", 10), 61, "0.20", 5, 100),

                Arguments.of(new VehicleTypeProperties.VehicleConfig("MEDIUM", 20), 0, "0.00", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("MEDIUM", 20), 1, "0.20", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("MEDIUM", 20), 60, "0.20", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("MEDIUM", 20), 61, "0.40", 5, 100),

                Arguments.of(new VehicleTypeProperties.VehicleConfig("LARGE", 40), 0, "0.00", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("LARGE", 40), 1, "0.40", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("LARGE", 40), 60, "0.40", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("LARGE", 40), 61, "0.80", 5, 100)
        );
    }

    @ParameterizedTest
    @MethodSource("vehicleConfigProvider")
    void calculate(
            VehicleTypeProperties.VehicleConfig vehicleConfig,
            long seconds,
            String expectedFee,
            int additionalChargeMinutes,
            int additionalChargePence
    ) {
        assertEquals(
                new BigDecimal(expectedFee),
                ParkingFeeCalculator.calculate(
                        vehicleConfig,
                        Duration.ofSeconds(seconds),
                        additionalChargeMinutes,
                        additionalChargePence
                )
        );
    }

    private static Stream<Arguments> vehicleAdditionalChargeConfigProvider() {
        return Stream.of(
                Arguments.of(new VehicleTypeProperties.VehicleConfig("SMALL", 10), 300, "1.50", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("SMALL", 10), 301, "1.60", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("SMALL", 10), 360, "1.60", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("SMALL", 10), 361, "1.70", 5, 100),

                Arguments.of(new VehicleTypeProperties.VehicleConfig("MEDIUM", 20), 300, "2.00", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("MEDIUM", 20), 301, "2.20", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("MEDIUM", 20), 360, "2.20", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("MEDIUM", 20), 361, "2.40", 5, 100),

                Arguments.of(new VehicleTypeProperties.VehicleConfig("LARGE", 40), 300, "3.00", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("LARGE", 40), 301, "3.40", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("LARGE", 40), 360, "3.40", 5, 100),
                Arguments.of(new VehicleTypeProperties.VehicleConfig("LARGE", 40), 361, "3.80", 5, 100)
        );
    }
    @ParameterizedTest
    @MethodSource("vehicleAdditionalChargeConfigProvider")
    void calculateAdditionalCharge(VehicleTypeProperties.VehicleConfig vehicleConfig, long seconds, String expectedFee, int additionalChargeMinutes, int additionalChargePence) {
        assertEquals(new BigDecimal(expectedFee), ParkingFeeCalculator.calculate(vehicleConfig, Duration.ofSeconds(seconds),additionalChargeMinutes, additionalChargePence));
    }
}