package com.rastro.automation.services.base;

import io.restassured.response.Response;

/**
 * Interface for API services
 * Implements Interface Segregation Principle
 */
public interface IApiService {

    Response get(String endpoint);

    Response post(String endpoint, Object body);

    Response put(String endpoint, Object body);

    Response delete(String endpoint);

    Response patch(String endpoint, Object body);
}
