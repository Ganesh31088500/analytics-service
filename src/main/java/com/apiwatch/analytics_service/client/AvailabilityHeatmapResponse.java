package com.apiwatch.analytics_service.client;

import java.util.UUID;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AvailabilityHeatmapResponse {

	  private UUID monitorId;

	    private Double availability;

	    private Long successfulExecutions;

	    private Long failedExecutions;

    
    

}