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
public class ExecutionHistoryResponse {

    private UUID id;

    private UUID monitorId;

    private Integer httpStatus;

    private Long responseTime;

    private String responseBody;

    private String errorMessage;

    /**
     * SUCCESS / FAILED
     */
    private String status;

    private LocalDateTime executedAt;

}
