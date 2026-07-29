package com.apiwatch.analytics_service.client;

import java.util.UUID;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlaComplianceResponse {

    private UUID monitorId;

    private Double slaTarget;

    private Double actualAvailability;

    private Boolean compliant;

}