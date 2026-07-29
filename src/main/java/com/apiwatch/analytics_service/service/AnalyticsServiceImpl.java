package com.apiwatch.analytics_service.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.apiwatch.analytics_service.client.AvailabilityHeatmapResponse;
import com.apiwatch.analytics_service.client.ExecutionHistoryResponse;
import com.apiwatch.analytics_service.client.MonitorResponse;
import com.apiwatch.analytics_service.client.MonitorServiceClient;
import com.apiwatch.analytics_service.client.SlaComplianceResponse;
import com.apiwatch.analytics_service.entity.AnalyticsMapper;
import com.apiwatch.analytics_service.entity.AnalyticsResponse;
import com.apiwatch.analytics_service.entity.MonitorAnalytics;
import com.apiwatch.analytics_service.excptions.AnalyticsNotFoundException;
import com.apiwatch.analytics_service.repository.MonitorAnalyticsRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class AnalyticsServiceImpl
        implements AnalyticsService {

    /*
     * Repository
     */
    private final MonitorAnalyticsRepository monitorAnalyticsRepository;

    /*
     * Feign Client
     */
    private final MonitorServiceClient monitorServiceClient;

    /*
     * Mapper
     */
    private final AnalyticsMapper analyticsMapper;
    @Override
    public AnalyticsResponse generateAnalytics(
            UUID monitorId) {

        log.info("Generating Analytics for Monitor : {}", monitorId);

        /*
         * Verify Monitor Exists
         */
        MonitorResponse monitor = null;
        log.info("Monitor Response : {}", monitor);
        log.info("API ID : {}", monitor.getApiId());

        try {

            monitor = monitorServiceClient.getMonitor(monitorId);

        } catch (Exception ex) {

            throw new AnalyticsNotFoundException(
                    "Monitor not found.");

        }

        /*
         * Get Execution History
         */
        List<ExecutionHistoryResponse> executions =
                monitorServiceClient.getExecutionHistory(
                        monitorId);

        if (executions.isEmpty()) {

            throw new AnalyticsNotFoundException(
                    "No execution history found.");

        }

        long totalExecutions = executions.size();

        long successfulExecutions =
                executions.stream()
                        .filter(e ->
                                "SUCCESS".equalsIgnoreCase(
                                        e.getStatus()))
                        .count();

        long failedExecutions =
                totalExecutions - successfulExecutions;

        double availability =
                (successfulExecutions * 100.0)
                        / totalExecutions;

        double successRate = availability;

        double failureRate =
                (failedExecutions * 100.0)
                        / totalExecutions;

        long averageResponseTime =
                Math.round(

                        executions.stream()

                                .mapToLong(
                                        ExecutionHistoryResponse::getResponseTime)

                                .average()

                                .orElse(0)

                );

        LocalDateTime lastExecution =
                executions.stream()

                        .map(ExecutionHistoryResponse::getExecutedAt)

                        .max(LocalDateTime::compareTo)

                        .orElse(null);

        LocalDateTime lastFailure =
                executions.stream()

                        .filter(e ->
                                "FAILED".equalsIgnoreCase(
                                        e.getStatus()))

                        .map(ExecutionHistoryResponse::getExecutedAt)

                        .max(LocalDateTime::compareTo)

                        .orElse(null);

        /*
         * Simple uptime / downtime calculation
         * (1 execution = 1 minute)
         */
        long uptimeMinutes = successfulExecutions;

        long downtimeMinutes = failedExecutions;

        MonitorAnalytics analytics =
                monitorAnalyticsRepository

                        .findByMonitorId(monitorId)

                        .orElse(MonitorAnalytics.builder()
                                .monitorId(monitorId)
                                .build());

        analytics.setAvailability(availability);

        analytics.setSuccessRate(successRate);

        analytics.setFailureRate(failureRate);

        analytics.setAverageResponseTime(
                averageResponseTime);

        analytics.setTotalExecutions(
                totalExecutions);

        analytics.setSuccessfulExecutions(
                successfulExecutions);

        analytics.setFailedExecutions(
                failedExecutions);

        analytics.setUptimeMinutes(
                uptimeMinutes);

        analytics.setDowntimeMinutes(
                downtimeMinutes);

        analytics.setLastExecution(
                lastExecution);

        analytics.setLastFailure(
                lastFailure);

        MonitorAnalytics saved =
                monitorAnalyticsRepository.save(
                        analytics);

        log.info("Analytics Generated Successfully.");

        AnalyticsResponse response =
                analyticsMapper.toResponse(saved);

        response.setApiId(
                monitor.getApiId()
        );

        return response;

    }
    @Override
    @Transactional(readOnly = true)
    public AnalyticsResponse getAnalytics(
            UUID monitorId) {

        MonitorAnalytics analytics =
                monitorAnalyticsRepository

                        .findByMonitorId(monitorId)

                        .orElseThrow(() ->
                                new AnalyticsNotFoundException(
                                        "Analytics not found."));

        return analyticsMapper.toResponse(
                analytics);

    }
    @Override
    @Transactional(readOnly = true)
    public List<AnalyticsResponse> getAllAnalytics() {

        return monitorAnalyticsRepository

                .findAll()

                .stream()

                .map(analyticsMapper::toResponse)

                .collect(Collectors.toList());

    }
    @Override
    public AnalyticsResponse refreshAnalytics(
            UUID monitorId) {

        log.info("Refreshing Analytics : {}",
                monitorId);

        return generateAnalytics(
                monitorId);

    }
    @Override
    public void deleteAnalytics(
            UUID monitorId) {

        if (!monitorAnalyticsRepository
                .existsByMonitorId(monitorId)) {

            throw new AnalyticsNotFoundException(
                    "Analytics not found.");

        }

        monitorAnalyticsRepository
                .deleteByMonitorId(monitorId);

        log.info("Analytics Deleted : {}",
                monitorId);

    }
    @Override
  public List<AvailabilityHeatmapResponse> getAvailabilityHeatmap() {

        return monitorAnalyticsRepository.findAll()  //Cannot infer type argument(s) for <R> map(Function<? super T,? extends R>)
                .stream()
                .map(this::mapToAvailabilityResponse)
                .toList();

    }
    private AvailabilityHeatmapResponse mapToAvailabilityResponse(
            MonitorAnalytics analytics) {

        return AvailabilityHeatmapResponse.builder()
                .monitorId(analytics.getMonitorId()) //The method monitorId(UUID) is undefined for the type AvailabilityHeatmapResponse.AvailabilityHeatmapResponseBuilder
                .availability(analytics.getAvailability())
                .successfulExecutions(analytics.getSuccessfulExecutions())
                .failedExecutions(analytics.getFailedExecutions())
                .build();
    }
    @Override
    public List<SlaComplianceResponse> getSlaCompliance() {

        final double SLA_TARGET = 99.90;

        return monitorAnalyticsRepository
                .findAll()
                .stream()
                .map(a -> SlaComplianceResponse.builder()
                        .monitorId(a.getMonitorId())
                        .slaTarget(SLA_TARGET)
                        .actualAvailability(a.getAvailability())
                        .compliant(a.getAvailability() >= SLA_TARGET)
                        .build())
                .toList();

    }
}