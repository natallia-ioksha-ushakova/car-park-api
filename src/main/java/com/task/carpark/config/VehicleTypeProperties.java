package com.task.carpark.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "vehicle")
@Validated
@AllArgsConstructor
public class VehicleTypeProperties {

    public record VehicleConfig(@NotBlank String name, @NotNull @Min(0) Integer price) {}

    @Getter
    private final Map<Integer, VehicleConfig> types;

}
