package com.task.carpark.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("additional.charge")
public record AdditionalChangeProperties (int minutes, int pence) {
}
