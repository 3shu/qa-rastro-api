package com.rastro.automation.config;

import io.restassured.response.Response;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * Test context manager to share data between steps
 * Implements Singleton pattern
 */
@Slf4j
@Getter
@Setter
public class TestContext {

    private static final ThreadLocal<TestContext> instance = ThreadLocal.withInitial(TestContext::new);

    private Response lastResponse;
    private String authToken;
    private String refreshToken;
    private Map<String, Object> testData;
    private Map<String, Object> scenarioContext;

    private TestContext() {
        this.testData = new HashMap<>();
        this.scenarioContext = new HashMap<>();
        log.debug("TestContext initialized");
    }

    public static TestContext getInstance() {
        return instance.get();
    }

    public static void reset() {
        getInstance().lastResponse = null;
        getInstance().authToken = null;
        getInstance().refreshToken = null;
        getInstance().testData.clear();
        getInstance().scenarioContext.clear();
        log.debug("TestContext reset");
    }

    public void setAuthToken(String token) {
        this.authToken = token;
        log.info("Auth token stored in context");
    }

    public void setRefreshToken(String token) {
        this.refreshToken = token;
        log.info("Refresh token stored in context");
    }

    public void storeData(String key, Object value) {
        this.testData.put(key, value);
        log.debug("Data stored in context: {} = {}", key, value);
    }

    public Object getData(String key) {
        return this.testData.get(key);
    }

    public void storeScenarioData(String key, Object value) {
        this.scenarioContext.put(key, value);
        log.debug("Scenario data stored: {} = {}", key, value);
    }

    public Object getScenarioData(String key) {
        return this.scenarioContext.get(key);
    }

    public boolean hasAuthToken() {
        return authToken != null && !authToken.isEmpty();
    }
}
