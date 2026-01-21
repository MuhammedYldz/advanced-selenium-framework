package com.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.framework.reports.TestListener;
import com.aventstack.extentreports.Status;

/**
 * This class provides a wrapper around Log4j2 for logging application events.
 * It also integrates with ExtentReports to log messages directly to the test report.
 */
public class Log {

    // Initialize Log4j instance
    private static final Logger Log = LogManager.getLogger(Log.class.getName());

    /**
     * Logs an informational message.
     * @param message The message to log.
     */
    public static void info(String message) {
        Log.info(message);
        if (TestListener.getTest() != null) {
            TestListener.getTest().log(Status.INFO, message);
        }
    }

    /**
     * Logs a warning message.
     * @param message The message to log.
     */
    public static void warn(String message) {
        Log.warn(message);
        if (TestListener.getTest() != null) {
            TestListener.getTest().log(Status.WARNING, message);
        }
    }

    /**
     * Logs an error message.
     * @param message The message to log.
     */
    public static void error(String message) {
        Log.error(message);
        if (TestListener.getTest() != null) {
            TestListener.getTest().log(Status.FAIL, message);
        }
    }

    /**
     * Logs a fatal error message.
     * @param message The message to log.
     */
    public static void fatal(String message) {
        Log.fatal(message);
        if (TestListener.getTest() != null) {
            TestListener.getTest().log(Status.FAIL, message);
        }
    }

    /**
     * Logs a debug message.
     * @param message The message to log.
     */
    public static void debug(String message) {
        Log.debug(message);
    }
}
