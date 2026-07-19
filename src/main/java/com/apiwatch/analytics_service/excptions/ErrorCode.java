package com.apiwatch.analytics_service.excptions;


public enum ErrorCode {

    /*
     * Success
     */
    SUCCESS("ANA_200"),

    /*
     * Validation
     */
    VALIDATION_ERROR("ANA_400"),

    /*
     * Analytics Errors
     */
    ANALYTICS_NOT_FOUND("ANA_404"),

    ANALYTICS_ALREADY_EXISTS("ANA_409"),

    ANALYTICS_CALCULATION_FAILED("ANA_500"),

    UNAUTHORIZED_ANALYTICS_ACCESS("ANA_403"),

    /*
     * Generic
     */
    INTERNAL_SERVER_ERROR("ANA_999");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

}