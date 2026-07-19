package com.apiwatch.analytics_service.excptions;


public class AnalyticsNotFoundException
        extends RuntimeException {

    public AnalyticsNotFoundException(
            String message) {

        super(message);

    }

}