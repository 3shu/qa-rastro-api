package com.rastro.automation.services;

import com.rastro.automation.models.request.LoginRequest;
import com.rastro.automation.models.request.RegisterRequest;
import com.rastro.automation.models.response.LoginResponse;
import com.rastro.automation.models.response.RegisterResponse;
import com.rastro.automation.services.base.BaseApiService;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import net.thucydides.core.annotations.Step;

/**
 * Authentication service for login, register, and logout operations
 * Implements Single Responsibility Principle
 */
@Slf4j
public class AuthService extends BaseApiService {

    private static final String AUTH_ENDPOINT = "/auth";
    private static final String LOGIN_ENDPOINT = AUTH_ENDPOINT + "/login";
    private static final String REGISTER_ENDPOINT = AUTH_ENDPOINT + "/register";
    private static final String LOGOUT_ENDPOINT = AUTH_ENDPOINT + "/logout";
    private static final String REFRESH_ENDPOINT = AUTH_ENDPOINT + "/refresh";

    @Step("Register new user with credentials")
    public Response register(RegisterRequest request) {
        log.info("Registering user: {}", request.getUsername());
        return post(REGISTER_ENDPOINT, request);
    }

    @Step("Login with credentials")
    public Response login(LoginRequest request) {
        log.info("Logging in user: {}", request.getUsername() != null ? request.getUsername() : request.getEmail());
        return post(LOGIN_ENDPOINT, request);
    }

    @Step("Logout current user")
    public Response logout() {
        log.info("Logging out user");
        return post(LOGOUT_ENDPOINT, null);
    }

    @Step("Refresh authentication token")
    public Response refreshToken(String refreshToken) {
        log.info("Refreshing token");
        return post(REFRESH_ENDPOINT, refreshToken);
    }

    /**
     * Register and extract response as object
     */
    public RegisterResponse registerAndGetResponse(RegisterRequest request) {
        Response response = register(request);
        return response.as(RegisterResponse.class);
    }

    /**
     * Login and extract response as object
     */
    public LoginResponse loginAndGetResponse(LoginRequest request) {
        Response response = login(request);
        return response.as(LoginResponse.class);
    }

    /**
     * Login and store tokens in context
     */
    @Step("Login and store authentication tokens")
    public void loginAndStoreTokens(LoginRequest request) {
        Response response = login(request);
        
        if (response.getStatusCode() == 200) {
            LoginResponse loginResponse = response.as(LoginResponse.class);
            
            // Store token (try different field names based on API response structure)
            String token = loginResponse.getToken() != null ? loginResponse.getToken() : loginResponse.getAccessToken();
            if (token != null) {
                testContext.setAuthToken(token);
                log.info("Authentication token stored successfully");
            }
            
            // Store refresh token if available
            if (loginResponse.getRefreshToken() != null) {
                testContext.setRefreshToken(loginResponse.getRefreshToken());
                log.info("Refresh token stored successfully");
            }
        } else {
            log.error("Login failed with status code: {}", response.getStatusCode());
        }
    }
}
