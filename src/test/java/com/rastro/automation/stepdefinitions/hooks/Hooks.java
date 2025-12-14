package com.rastro.automation.stepdefinitions.hooks;

import com.rastro.automation.config.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import lombok.extern.slf4j.Slf4j;
import net.serenitybdd.core.Serenity;

/**
 * Cucumber hooks for setup and teardown
 */
@Slf4j
public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        log.info("========================================");
        log.info("Starting scenario: {}", scenario.getName());
        log.info("Tags: {}", scenario.getSourceTagNames());
        log.info("========================================");
        
        TestContext.reset();
        Serenity.recordReportData().withTitle("Scenario").andContents(scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        log.info("========================================");
        log.info("Finished scenario: {}", scenario.getName());
        log.info("Status: {}", scenario.getStatus());
        log.info("========================================");

        // Capture failure information
        if (scenario.isFailed()) {
            log.error("Scenario failed: {}", scenario.getName());
            TestContext context = TestContext.getInstance();
            if (context.getLastResponse() != null) {
                Serenity.recordReportData()
                        .withTitle("Failed Response")
                        .andContents(context.getLastResponse().asPrettyString());
            }
        }
    }
}
