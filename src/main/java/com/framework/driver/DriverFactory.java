package com.framework.driver;

import com.framework.config.ConfigurationManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * This class centralizes the logic for browser creation.
 * It reads the browser type from the configuration and initializes the appropriate WebDriver.
 */
public class DriverFactory {

    /**
     * Initializes the WebDriver based on the configuration settings.
     * It checks if a driver already exists and creates a new one if not.
     * Supported browsers: Chrome, Firefox, Edge.
     */
    public static void initDriver() {
        if (DriverManager.getDriver() == null) {
            String browser = ConfigurationManager.configuration().browser();
            WebDriver driver;

            switch (browser.toLowerCase()) {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    if (ConfigurationManager.configuration().headless()) {
                        chromeOptions.addArguments("--headless=new");
                    }
                    driver = new ChromeDriver(chromeOptions);
                    break;
                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    if (ConfigurationManager.configuration().headless()) {
                        firefoxOptions.addArguments("-headless");
                    }
                    driver = new FirefoxDriver(firefoxOptions);
                    break;
                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (ConfigurationManager.configuration().headless()) {
                        edgeOptions.addArguments("--headless");
                    }
                    driver = new EdgeDriver(edgeOptions);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid browser name: " + browser);
            }

            driver.manage().window().maximize();
            DriverManager.setDriver(driver);
        }
    }
}
