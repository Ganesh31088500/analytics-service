package com.apiwatch.analytics_service.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.apiwatch.analytics_service.entity.MonitorAnalytics;

@Repository
public interface MonitorAnalyticsRepository
        extends JpaRepository<MonitorAnalytics, UUID> {

    /**
     * Find Analytics By Monitor Id
     */
    Optional<MonitorAnalytics> findByMonitorId(
            UUID monitorId);

    /**
     * Check Analytics Exists
     */
    boolean existsByMonitorId(
            UUID monitorId);

    /**
     * Delete Analytics By Monitor Id
     */
    void deleteByMonitorId(
            UUID monitorId);

}