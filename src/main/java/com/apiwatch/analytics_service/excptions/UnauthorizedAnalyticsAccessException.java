package com.apiwatch.analytics_service.excptions;

public class UnauthorizedAnalyticsAccessException
extends RuntimeException {

public UnauthorizedAnalyticsAccessException(
    String message) {

super(message);

}

}