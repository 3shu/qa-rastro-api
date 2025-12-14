package com.rastro.automation.services.base;

import com.rastro.automation.config.ApiConfig;
import com.rastro.automation.config.TestContext;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.extern.slf4j.Slf4j;
import net.serenitybdd.rest.SerenityRest;

import static io.restassured.RestAssured.given;

/**
 * Base API service implementation
 * Implements Open/Closed Principle and DRY
 */
@Slf4j
public abstract class BaseApiService implements IApiService {

    protected final TestContext testContext;

    protected BaseApiService() {
        this.testContext = TestContext.getInstance();
    }

    /**
     * Get request specification based on authentication state
     */
    protected RequestSpecification getRequestSpec() {
        if (testContext.hasAuthToken()) {
            return ApiConfig.getAuthenticatedRequestSpec(testContext.getAuthToken());
        }
        return ApiConfig.getPublicRequestSpec();
    }

    @Override
    public Response get(String endpoint) {
        log.info("GET request to: {}", endpoint);
        Response response = SerenityRest.given()
                .spec(getRequestSpec())
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        testContext.setLastResponse(response);
        logResponse(response);
        return response;
    }

    @Override
    public Response post(String endpoint, Object body) {
        log.info("POST request to: {} with body: {}", endpoint, body);
        Response response = SerenityRest.given()
                .spec(getRequestSpec())
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();

        testContext.setLastResponse(response);
        logResponse(response);
        return response;
    }

    @Override
    public Response put(String endpoint, Object body) {
        log.info("PUT request to: {} with body: {}", endpoint, body);
        Response response = SerenityRest.given()
                .spec(getRequestSpec())
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();

        testContext.setLastResponse(response);
        logResponse(response);
        return response;
    }

    @Override
    public Response delete(String endpoint) {
        log.info("DELETE request to: {}", endpoint);
        Response response = SerenityRest.given()
                .spec(getRequestSpec())
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();

        testContext.setLastResponse(response);
        logResponse(response);
        return response;
    }

    @Override
    public Response patch(String endpoint, Object body) {
        log.info("PATCH request to: {} with body: {}", endpoint, body);
        Response response = SerenityRest.given()
                .spec(getRequestSpec())
                .body(body)
                .when()
                .patch(endpoint)
                .then()
                .extract()
                .response();

        testContext.setLastResponse(response);
        logResponse(response);
        return response;
    }

    /**
     * Log response details
     */
    protected void logResponse(Response response) {
        log.info("Response status: {}", response.getStatusCode());
        log.debug("Response body: {}", response.getBody().asPrettyString());
        log.debug("Response time: {} ms", response.getTime());
    }
}
