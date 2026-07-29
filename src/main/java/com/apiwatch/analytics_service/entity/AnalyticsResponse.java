package com.apiwatch.analytics_service.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsResponse {

    private UUID id;

    private UUID monitorId;

    private Double availability;

    private Double successRate;
    private UUID apiId;
    private Double failureRate;

    private Long averageResponseTime;

    private Long totalExecutions;

    private Long successfulExecutions;

    private Long failedExecutions;

    private Long uptimeMinutes;

    private Long downtimeMinutes;

    private LocalDateTime lastExecution;

    private LocalDateTime lastFailure;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}