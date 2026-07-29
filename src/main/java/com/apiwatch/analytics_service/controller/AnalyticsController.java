package com.apiwatch.analytics_service.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.apiwatch.analytics_service.client.AvailabilityHeatmapResponse;
import com.apiwatch.analytics_service.client.SlaComplianceResponse;
import com.apiwatch.analytics_service.entity.AnalyticsResponse;
import com.apiwatch.analytics_service.service.AnalyticsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/analytics")
@RequiredArgsConstructor
@Validated
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    /**
     * Generate Analytics
     */
    @PostMapping("/{monitorId}/generate")
    public ResponseEntity<AnalyticsResponse> generateAnalytics(
            @PathVariable UUID monitorId) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(analyticsService.generateAnalytics(
                        monitorId));

    }
    @GetMapping("/sla-compliance")
    public ResponseEntity<List<SlaComplianceResponse>>
    getSlaCompliance() {

        return ResponseEntity.ok(
                analyticsService.getSlaCompliance());

    }
    @GetMapping("/availability-heatmap")
    public ResponseEntity<List<AvailabilityHeatmapResponse>>
    getAvailabilityHeatmap() {

        return ResponseEntity.ok(
                analyticsService.getAvailabilityHeatmap());

    }

    /**
     * Get Analytics By Monitor Id
     */
    @GetMapping("/{monitorId}")
    public ResponseEntity<AnalyticsResponse> getAnalytics(
            @PathVariable UUID monitorId) {

        return ResponseEntity.ok(
                analyticsService.getAnalytics(
                        monitorId));

    }

    /**
     * Get All Analytics
     */
    @GetMapping
    public ResponseEntity<List<AnalyticsResponse>> getAllAnalytics() {

        return ResponseEntity.ok(
                analyticsService.getAllAnalytics());

    }

    /**
     * Refresh Analytics
     */
    @PutMapping("/{monitorId}/refresh")
    public ResponseEntity<AnalyticsResponse> refreshAnalytics(
            @PathVariable UUID monitorId) {

        return ResponseEntity.ok(
                analyticsService.refreshAnalytics(
                        monitorId));

    }

    /**
     * Delete Analytics
     */
    @DeleteMapping("/{monitorId}")
    public ResponseEntity<Void> deleteAnalytics(
            @PathVariable UUID monitorId) {

        analyticsService.deleteAnalytics(
                monitorId);

        return ResponseEntity
                .noContent()
                .build();

    }

}