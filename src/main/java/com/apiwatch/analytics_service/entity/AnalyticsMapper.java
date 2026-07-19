package com.apiwatch.analytics_service.entity;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.apiwatch.analytics_service.entity.MonitorAnalytics;


@Mapper(componentModel = "spring")
public interface AnalyticsMapper {

    /**
     * Entity -> Response
     */
    AnalyticsResponse toResponse(
            MonitorAnalytics analytics);

}