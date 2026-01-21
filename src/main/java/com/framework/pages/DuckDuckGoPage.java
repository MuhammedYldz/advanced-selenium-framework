package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

/**
 * This page object represents the DuckDuckGo search page, used to avoid Google's consent popups.
 */
public class DuckDuckGoPage extends BasePage {

    // Uses ID locator for better specificity.
    // private final By searchBox = By.name("q");
    private final By searchBox = By.id("searchbox_input");

    /**
     * Searches for the given query string.
     * @param query The text to search for.
     */
    public void searchFor(String query) {
        waitForPageLoad();
        sendKeys(searchBox, query);
        sendKeys(searchBox, Keys.ENTER.toString());
    }

    /**
     * Waits for the title to contain the partial title and returns the full title.
     * @param partialTitle The expected part of the title.
     * @return The full page title.
     */
    public String getTitleAfterSearch(String partialTitle) {
        waitForTitle(partialTitle);
        return driver.getTitle();
    }
}
