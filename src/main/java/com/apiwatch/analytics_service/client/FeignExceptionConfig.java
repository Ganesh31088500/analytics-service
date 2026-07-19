package com.apiwatch.analytics_service.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.Logger;

@Configuration
public class FeignExceptionConfig {

    @Bean
    Logger.Level feignLoggerLevel() {

        return Logger.Level.FULL;

    }

}