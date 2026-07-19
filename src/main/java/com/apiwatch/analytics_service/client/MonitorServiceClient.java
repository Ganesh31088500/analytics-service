package com.apiwatch.analytics_service.client;


import java.util.List;
import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@FeignClient(
        name = "MONITORING-SERVICE",
        configuration = FeignExceptionConfig.class
)
public interface MonitorServiceClient {

    /**
     * Get Monitor By Id
     */
    @GetMapping("/api/v1/monitors/{monitorId}")
    MonitorResponse getMonitor(
            @PathVariable UUID monitorId);

    /**
     * Get All Monitors
     */
    @GetMapping("/api/v1/monitors")
    List<MonitorResponse> getAllMonitors();

    /**
     * Get Execution History
     */
    @GetMapping("/api/v1/monitors/{monitorId}/history")
    List<ExecutionHistoryResponse> getExecutionHistory(
            @PathVariable UUID monitorId);

}