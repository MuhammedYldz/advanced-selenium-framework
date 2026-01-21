package com.framework.base;

import com.framework.config.ConfigurationManager;
import com.framework.driver.DriverFactory;
import com.framework.driver.DriverManager;
import com.framework.reports.TestListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

/**
 * This class handles the setup and teardown of the WebDriver.
 * It uses the @Listeners annotation to ensure the reporting listener is attached to all tests.
 */
@Listeners(TestListener.class)
public class BaseTest {

    /**
     * Initializes the WebDriver and navigates to the base URL before each test method.
     */
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
        DriverManager.getDriver().get(ConfigurationManager.configuration().url());
    }

    /**
     * Quits the WebDriver after each test method.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
