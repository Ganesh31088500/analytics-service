package com.apiwatch.analytics_service.excptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Analytics Not Found
     */
    @ExceptionHandler(AnalyticsNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleAnalyticsNotFound(
            AnalyticsNotFoundException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiErrorResponse.builder()
                        .errorCode(ErrorCode.ANALYTICS_NOT_FOUND.getCode())
                        .message(ex.getMessage())
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build());

    }

    /**
     * Analytics Already Exists
     */
    @ExceptionHandler(AnalyticsAlreadyExistsException.class)
    public ResponseEntity<ApiErrorResponse> handleAnalyticsAlreadyExists(
            AnalyticsAlreadyExistsException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiErrorResponse.builder()
                        .errorCode(ErrorCode.ANALYTICS_ALREADY_EXISTS.getCode())
                        .message(ex.getMessage())
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build());

    }

    /**
     * Analytics Calculation Failed
     */
    @ExceptionHandler(AnalyticsCalculationException.class)
    public ResponseEntity<ApiErrorResponse> handleAnalyticsCalculationException(
            AnalyticsCalculationException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiErrorResponse.builder()
                        .errorCode(ErrorCode.ANALYTICS_CALCULATION_FAILED.getCode())
                        .message(ex.getMessage())
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build());

    }

    /**
     * Unauthorized Analytics Access
     */
    @ExceptionHandler(UnauthorizedAnalyticsAccessException.class)
    public ResponseEntity<ApiErrorResponse> handleUnauthorizedAnalyticsAccess(
            UnauthorizedAnalyticsAccessException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiErrorResponse.builder()
                        .errorCode(ErrorCode.UNAUTHORIZED_ANALYTICS_ACCESS.getCode())
                        .message(ex.getMessage())
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build());

    }

    /**
     * Validation Errors
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {

            errors.put(
                    error.getField(),
                    error.getDefaultMessage());

        }

        return ResponseEntity.badRequest()
                .body(ValidationErrorResponse.builder()
                        .errorCode(ErrorCode.VALIDATION_ERROR.getCode())
                        .message("Validation Failed")
                        .errors(errors)
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build());

    }

    /**
     * Generic Exception
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleException(
            Exception ex,
            HttpServletRequest request) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiErrorResponse.builder()
                        .errorCode(ErrorCode.INTERNAL_SERVER_ERROR.getCode())
                        .message(ex.getMessage())
                        .path(request.getRequestURI())
                        .timestamp(LocalDateTime.now())
                        .build());

    }

}