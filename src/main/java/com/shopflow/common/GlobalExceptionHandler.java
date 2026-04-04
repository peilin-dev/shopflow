package com.shopflow.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Handle business exceptions
    @ExceptionHandler(RuntimeException.class)
    public Result<String> handleRuntimeException(RuntimeException e) {
        log.error("Business exception: {}", e.getMessage());
        return Result.error(e.getMessage());
    }

    // Handle other exceptions
    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        log.error("System exception: {}", e.getMessage());
        return Result.error("System is busy, please try again later");
    }
}