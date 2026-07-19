package com.apiwatch.analytics_service.client;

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
public class MonitorResponse {

    private UUID id;

    private UUID apiId;

    private String name;

    private String monitorType;

    private String interval;

    private Integer timeoutSeconds;

    private Integer expectedStatus;

    private String expectedResponse;

    private Boolean enabled;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}