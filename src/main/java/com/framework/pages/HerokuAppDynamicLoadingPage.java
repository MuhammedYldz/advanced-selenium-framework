package com.framework.pages;

import org.openqa.selenium.By;

/**
 * This page object handles the Dynamic Loading page (Example 1).
 * It demonstrates waiting for hidden elements to appear.
 */
public class HerokuAppDynamicLoadingPage extends BasePage {

    private final By startButton = By.cssSelector("#start button");
    private final By finishText = By.cssSelector("#finish h4");

    /**
     * Navigates to the Dynamic Loading Example 1 page.
     */
    public void navigateToPage() {
        // Uses Example 1: Element on page that is hidden
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
    }

    /**
     * Clicks the start button to trigger the loading process.
     */
    public void startLoading() {
        click(startButton);
    }

    /**
     * Waits for and retrieves the text that appears after loading.
     * This implicitly tests the explicit wait functionality.
     * @return The finish text.
     */
    public String getFinishText() {
        return getText(finishText);
    }
}
