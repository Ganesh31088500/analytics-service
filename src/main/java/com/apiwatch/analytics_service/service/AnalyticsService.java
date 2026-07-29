package com.apiwatch.analytics_service.service;

import java.util.List;
import java.util.UUID;

import com.apiwatch.analytics_service.client.AvailabilityHeatmapResponse;
import com.apiwatch.analytics_service.client.SlaComplianceResponse;
import com.apiwatch.analytics_service.entity.AnalyticsResponse;



public interface AnalyticsService {

    /**
     * Generate Analytics for a Monitor
     */
    AnalyticsResponse generateAnalytics(
            UUID monitorId);

    /**
     * Get Analytics by Monitor Id
     */
    AnalyticsResponse getAnalytics(
            UUID monitorId);
    List<AvailabilityHeatmapResponse> getAvailabilityHeatmap();
    /**
     * Get All Analytics
     */
    List<SlaComplianceResponse> getSlaCompliance();
    List<AnalyticsResponse> getAllAnalytics();

    /**
     * Refresh Analytics
     */
    AnalyticsResponse refreshAnalytics(
            UUID monitorId);

    /**
     * Delete Analytics
     */
    void deleteAnalytics(
            UUID monitorId);

}