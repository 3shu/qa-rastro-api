package com.rastro.automation.config;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration manager for environment-specific settings
 * Implements Single Responsibility Principle
 */
@Slf4j
@Getter
public class EnvironmentConfig {

    private static EnvironmentConfig instance;
    private final Properties properties;
    private final String environment;

    private EnvironmentConfig() {
        this.environment = System.getProperty("env", "local");
        this.properties = loadProperties();
        log.info("Environment configuration loaded for: {}", environment);
    }

    public static synchronized EnvironmentConfig getInstance() {
        if (instance == null) {
            instance = new EnvironmentConfig();
        }
        return instance;
    }

    private Properties loadProperties() {
        Properties props = new Properties();
        String fileName = String.format("config/%s.properties", environment);

        try (InputStream input = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (input != null) {
                props.load(input);
                log.info("Loaded properties from: {}", fileName);
            } else {
                log.warn("Property file not found: {}, using defaults", fileName);
                loadDefaultProperties(props);
            }
        } catch (IOException e) {
            log.error("Error loading properties file: {}", fileName, e);
            loadDefaultProperties(props);
        }

        // Override with system properties if present
        props.putAll(System.getProperties());
        return props;
    }

    private void loadDefaultProperties(Properties props) {
        props.setProperty("base.url", "http://localhost:8080");
        props.setProperty("api.version", "v1");
        props.setProperty("api.timeout", "30000");
    }

    public String getBaseUrl() {
        return properties.getProperty("base.url", "http://localhost:8080");
    }

    public String getApiVersion() {
        return properties.getProperty("api.version", "v1");
    }

    public int getTimeout() {
        return Integer.parseInt(properties.getProperty("api.timeout", "30000"));
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
