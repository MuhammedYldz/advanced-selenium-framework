package com.framework.pages;

import com.framework.config.ConfigurationManager;
import com.framework.driver.DriverManager;
import com.framework.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * This class abstracts common WebDriver actions.
 * It uses explicit waits by default to ensure stability and reduce flakiness.
 */
public abstract class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * Constructor for BasePage.
     * Initializes the driver and wait objects.
     */
    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigurationManager.configuration().timeout()));
    }

    /**
     * Clicks on an element identified by the locator.
     * Waits for the element to be clickable before clicking.
     * @param locator The By locator of the element.
     */
    protected void click(By locator) {
        Log.info("Clicking on element: " + locator);
        waitForElementToBeClickable(locator).click();
    }

    /**
     * Sends keys to an element identified by the locator.
     * Clears the element before typing.
     * @param locator The By locator of the element.
     * @param text The text to type.
     */
    protected void sendKeys(By locator, String text) {
        Log.info("Typing text '" + text + "' into: " + locator);
        WebElement element = waitForElementToBeVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Gets the visible text of an element.
     * @param locator The By locator of the element.
     * @return The text content of the element.
     */
    protected String getText(By locator) {
        String text = waitForElementToBeVisible(locator).getText();
        Log.info("Got text '" + text + "' from: " + locator);
        return text;
    }

    /**
     * Checks if an element is displayed.
     * @param locator The By locator of the element.
     * @return True if displayed, false otherwise.
     */
    protected boolean isDisplayed(By locator) {
        try {
            return waitForElementToBeVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Waits for an element to be visible.
     * @param locator The By locator of the element.
     * @return The visible WebElement.
     */
    protected WebElement waitForElementToBeVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits for an element to be clickable.
     * @param locator The By locator of the element.
     * @return The clickable WebElement.
     */
    protected WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    /**
     * Waits for the page title to contain the specified text.
     * @param title The title text to wait for.
     */
    protected void waitForTitle(String title) {
        wait.until(ExpectedConditions.titleContains(title));
    }

    /**
     * Waits for the page load to complete (document.readyState = complete).
     */
    public void waitForPageLoad() {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
    }

    // --- Advanced Interaction Methods ---

    /**
     * Executes a JavaScript snippet.
     * @param script The JavaScript code to execute.
     * @param args Optional arguments for the script.
     */
    protected void executeJavascript(String script, Object... args) {
        ((JavascriptExecutor) driver).executeScript(script, args);
    }

    /**
     * Scrolls the page until the element is visible.
     * @param locator The By locator of the element.
     */
    protected void scrollToElement(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        executeJavascript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Scrolls to the bottom of the page.
     */
    protected void scrollToBottom() {
        executeJavascript("window.scrollTo(0, document.body.scrollHeight)");
    }

    /**
     * Switches to an iframe identified by the locator.
     * @param locator The By locator of the iframe.
     */
    protected void switchToIframe(By locator) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    /**
     * Switches focus back to the default content.
     */
    protected void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    /**
     * Switches to a new window handle.
     * Assumes there are only two windows open.
     */
    protected void switchToNewWindow() {
        String currentHandle = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(currentHandle)) {
                driver.switchTo().window(handle);
                return;
            }
        }
    }
    
    /**
     * Switches to a specific window by its handle.
     * @param windowHandle The handle of the window to switch to.
     */
    protected void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }
    
    /**
     * Retrieves the handle of the current window.
     * @return The current window handle.
     */
    protected String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    /**
     * Waits for an alert to be present and accepts it.
     */
    protected void alertAccept() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }
}
