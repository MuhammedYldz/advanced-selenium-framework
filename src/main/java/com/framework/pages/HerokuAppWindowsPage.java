package com.framework.pages;

import org.openqa.selenium.By;

/**
 * This page object handles the Multiple Windows page.
 * It demonstrates switching between browser windows/tabs.
 */
public class HerokuAppWindowsPage extends BasePage {

    private final By clickHereLink = By.linkText("Click Here");
    private final By newWindowText = By.cssSelector("h3");

    /**
     * Navigates to the Windows page.
     */
    public void navigateToPage() {
        driver.get("https://the-internet.herokuapp.com/windows");
    }

    /**
     * Clicks the link to open a new window.
     */
    public void openNewWindow() {
        click(clickHereLink);
    }

    /**
     * Switches focus to the newly opened tab/window.
     */
    public void switchToNewTab() {
        switchToNewWindow();
    }

    /**
     * Retrieves text from the new window.
     * @return The text content of the h3 element.
     */
    public String getNewWindowText() {
        return getText(newWindowText);
    }
    
    /**
     * Gets the current window handle.
     * @return The window handle identifier.
     */
    public String getCurrentHandle() {
        return getCurrentWindowHandle();
    }
    
    /**
     * Switches back to the original window using its handle.
     * @param handle The handle of the original window.
     */
    public void switchToOriginalTab(String handle) {
        switchToWindow(handle);
    }
}
