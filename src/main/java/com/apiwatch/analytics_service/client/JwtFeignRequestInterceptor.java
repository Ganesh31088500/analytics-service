package com.apiwatch.analytics_service.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import feign.RequestInterceptor;

@Configuration
public class JwtFeignRequestInterceptor {

    @Bean
    RequestInterceptor jwtRequestInterceptor() {

        return requestTemplate -> {

            Authentication authentication =
                    SecurityContextHolder
                            .getContext()
                            .getAuthentication();

            if (authentication == null) {
                return;
            }

            Object credentials =
                    authentication.getCredentials();

            if (credentials instanceof String token &&
                    !token.isBlank()) {

                requestTemplate.header(
                        "Authorization",
                        "Bearer " + token);

            }

        };

    }

}