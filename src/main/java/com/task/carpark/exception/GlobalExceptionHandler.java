package com.task.carpark.exception;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception exception) {
        Map<String, String> map = createUnexpectedErrorMap("Unexpected server error");
        log.error("Unknown exception", exception);
        return ResponseEntity.internalServerError().body(map);
    }


    @ExceptionHandler({CarParkFullException.class, VehicleTypeException.class, CarAlreadyParkedException.class, VehicleNotFoundException.class})
    public ResponseEntity<Map<String, String>> handleCustomException(RuntimeException exception) {
        Map<String, String> map = createUnexpectedErrorMap(exception.getMessage());
        return switch (exception) {
            case CarParkFullException e -> ResponseEntity.status(HttpStatus.CONFLICT).body(map);
            case VehicleTypeException e -> ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
            case CarAlreadyParkedException e -> ResponseEntity.status(HttpStatus.CONFLICT).body(map);
            case VehicleNotFoundException e -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
            default -> {
                log.error("Unknown custom exception", exception);
                yield ResponseEntity.status(HttpStatus.BAD_REQUEST).body(createUnexpectedErrorMap("Unknown custom exception"));
            }
        };
    }

    private @NonNull Map<String, String> createUnexpectedErrorMap(String message) {
        Map<String, String> map = new HashMap<>();
        map.put("message", message);
        return map;
    }

}
