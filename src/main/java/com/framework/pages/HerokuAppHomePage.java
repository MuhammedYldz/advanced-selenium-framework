package com.framework.pages;

import org.openqa.selenium.By;

/**
 * This page object represents the Home Page of the HerokuApp test site.
 * It provides methods to navigate to various sub-pages.
 */
public class HerokuAppHomePage extends BasePage {

    /**
     * Navigates to a specific path on the HerokuApp site.
     * @param path The URL path component to append to the base URL.
     */
    public void navigateTo(String path) {
        driver.get("https://the-internet.herokuapp.com/" + path);
    }
}
