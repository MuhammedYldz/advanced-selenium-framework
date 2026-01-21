package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HerokuAppIframePage extends BasePage {
    
    private final By iframe = By.id("mce_0_ifr");
    private final By editorBody = By.id("tinymce");
    private final By boldButton = By.cssSelector("button[title='Bold']");

    /**
     * Navigates to the Iframe page.
     * @return HerokuAppIframePage for method chaining
     */
    public HerokuAppIframePage navigateToPage() {
        driver.get("https://the-internet.herokuapp.com/iframe");
        return this;
    }

    /**
     * Types text into the WYSIWYG editor using Javascript for stability.
     * @param text The text to type
     * @return HerokuAppIframePage for method chaining
     */
    public HerokuAppIframePage typeInEditor(String text) {
        switchToIframe(iframe);
        WebElement body = waitForElementToBeVisible(editorBody);
        // Use JS to set text content directly to avoid flakiness with sendKeys on contenteditable
        executeJavascript("arguments[0].innerHTML = '<p>' + arguments[1] + '</p>';", body, text);
        switchToDefaultContent();
        return this;
    }

    /**
     * Retrieves the text from the editor.
     * @return The text content
     */
    public String getEditorText() {
        switchToIframe(iframe);
        String text = getText(editorBody);
        switchToDefaultContent();
        return text;
    }
}
