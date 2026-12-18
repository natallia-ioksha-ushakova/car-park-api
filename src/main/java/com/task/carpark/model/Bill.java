package com.task.carpark.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Bill (String billId, String vehicleReg, BigDecimal vehicleCharge, LocalDateTime timeIn, LocalDateTime timeOut) {
}
