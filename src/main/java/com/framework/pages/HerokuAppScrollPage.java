package com.framework.pages;

import org.openqa.selenium.By;

/**
 * This page object handles the Infinite Scroll page (or Large DOM page).
 * It demonstrates scrolling capabilities.
 */
public class HerokuAppScrollPage extends BasePage {

    // Target element to scroll to (using 'Large & Deep DOM' page for simplicity)
    private final By targetElement = By.id("large-table");

    /**
     * Navigates to the Large DOM page.
     */
    public void navigateToPage() {
        driver.get("https://the-internet.herokuapp.com/large");
    }

    /**
     * Scrolls the page until the target table is visible.
     */
    public void scrollToTable() {
        scrollToElement(targetElement);
    }

    /**
     * Checks if the target table is displayed.
     * @return true if the table is displayed, false otherwise.
     */
    public boolean isTableDisplayed() {
        return isDisplayed(targetElement);
    }
}
