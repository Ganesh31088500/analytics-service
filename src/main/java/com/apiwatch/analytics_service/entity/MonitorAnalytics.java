package com.apiwatch.analytics_service.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "monitor_analytics")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class MonitorAnalytics extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Monitor Id from Monitoring Service
     */
    @Column(name = "monitor_id",
            nullable = false,
            unique = true)
    private UUID monitorId;

    /**
     * Availability Percentage
     */
    @Column(nullable = false)
    private Double availability;

    /**
     * Success Percentage
     */
    @Column(name = "success_rate",
            nullable = false)
    private Double successRate;

    /**
     * Failure Percentage
     */
    @Column(name = "failure_rate",
            nullable = false)
    private Double failureRate;

    /**
     * Average Response Time (ms)
     */
    @Column(name = "average_response_time",
            nullable = false)
    private Long averageResponseTime;

    /**
     * Total Executions
     */
    @Column(name = "total_executions",
            nullable = false)
    private Long totalExecutions;

    /**
     * Successful Executions
     */
    @Column(name = "successful_executions",
            nullable = false)
    private Long successfulExecutions;

    /**
     * Failed Executions
     */
    @Column(name = "failed_executions",
            nullable = false)
    private Long failedExecutions;

    /**
     * Uptime in Minutes
     */
    @Column(name = "uptime_minutes",
            nullable = false)
    private Long uptimeMinutes;

    /**
     * Downtime in Minutes
     */
    @Column(name = "downtime_minutes",
            nullable = false)
    private Long downtimeMinutes;

    /**
     * Last Execution Time
     */
    @Column(name = "last_execution")
    private LocalDateTime lastExecution;

    /**
     * Last Failure Time
     */
    @Column(name = "last_failure")
    private LocalDateTime lastFailure;

}