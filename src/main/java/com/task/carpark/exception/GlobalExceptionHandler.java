package com.task.carpark.exception;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> hangleException(Exception exception) {
        Map<String, String> map = createUnexpectedErrorMap();
        log.error("Unknown exception. {}", Arrays.toString(exception.getStackTrace()));
        return ResponseEntity.internalServerError().body(map);
    }



    @ExceptionHandler({CarParkFullException.class, VehicleTypeException.class, CarAlreadyParkedException.class, VehicleNotFoundException.class})
    public ResponseEntity<Map<String, String>> handleCustomException(RuntimeException exception) {
        Map<String, String> map = new HashMap<>();
        map.put("message", exception.getMessage());
        return switch (exception){
            case CarParkFullException e -> ResponseEntity.status(HttpStatus.CONFLICT).body(map);
            case VehicleTypeException e -> ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
            case CarAlreadyParkedException e -> ResponseEntity.status(HttpStatus.CONFLICT).body(map);
            case VehicleNotFoundException e -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
            default -> {
                log.error("Unknown custom exception. {}", Arrays.toString(exception.getStackTrace()));
                yield   ResponseEntity.status(HttpStatus.BAD_REQUEST).body(createUnexpectedErrorMap());
            }
        };
    }

    private @NonNull Map<String, String> createUnexpectedErrorMap() {
        Map<String, String> map = new HashMap<>();
        map.put("message", "Unexpected server error");
        return map;
    }

}
