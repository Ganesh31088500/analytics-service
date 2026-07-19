package com.apiwatch.analytics_service.excptions;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ValidationErrorResponse {

    private String errorCode;

    private String message;

    private Map<String, String> errors;

    private String path;

    private LocalDateTime timestamp;

}