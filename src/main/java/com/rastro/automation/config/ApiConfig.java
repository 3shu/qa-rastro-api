package com.rastro.automation.config;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.extern.slf4j.Slf4j;

/**
 * API configuration for REST Assured specifications
 * Implements Builder pattern and Single Responsibility Principle
 */
@Slf4j
public class ApiConfig {

    private static final EnvironmentConfig envConfig = EnvironmentConfig.getInstance();

    /**
     * Get base request specification
     */
    public static RequestSpecification getBaseRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(envConfig.getBaseUrl())
                .setBasePath("/api/" + envConfig.getApiVersion())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }

    /**
     * Get authenticated request specification with token
     */
    public static RequestSpecification getAuthenticatedRequestSpec(String token) {
        return new RequestSpecBuilder()
                .addRequestSpecification(getBaseRequestSpec())
                .addHeader("Authorization", "Bearer " + token)
                .build();
    }

    /**
     * Get request specification without authentication
     */
    public static RequestSpecification getPublicRequestSpec() {
        return getBaseRequestSpec();
    }
}
