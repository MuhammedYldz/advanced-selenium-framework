package com.framework.driver;

import org.openqa.selenium.WebDriver;

/**
 * Singleton-like Driver Manager using ThreadLocal.
 * <p>
 * This class handles the lifecycle of the WebDriver instances.
 * It uses {@link ThreadLocal} to ensure that each thread has its own isolated WebDriver instance,
 * which is a requirement for running tests in parallel without race conditions.
 * </p>
 */
public final class DriverManager {

    private DriverManager() {}

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    /**
     * Gets the WebDriver instance for the current thread.
     * @return The WebDriver instance.
     */
    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    /**
     * Sets the WebDriver instance for the current thread.
     * @param driver The WebDriver instance to set.
     */
    public static void setDriver(WebDriver driver) {
        DRIVER.set(driver);
    }

    /**
     * Quits the WebDriver instance for the current thread and removes it from ThreadLocal.
     * This prevents memory leaks and ensures a clean state for the next test.
     */
    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            DRIVER.remove();
        }
    }
}
