package com.apiwatch.analytics_service.excptions;

public class AnalyticsAlreadyExistsException
extends RuntimeException {

public AnalyticsAlreadyExistsException(
    String message) {

super(message);

}

}