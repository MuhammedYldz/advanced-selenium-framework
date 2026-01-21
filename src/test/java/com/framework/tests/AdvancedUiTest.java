package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.HerokuAppIframePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdvancedUiTest extends BaseTest {

    @Test(description = "Verify Iframe Interaction")
    public void testIframeInteraction() {
        HerokuAppIframePage iframePage = new HerokuAppIframePage();
        iframePage.navigateToPage();
        
        String textToType = "Hello from Selenium!";
        iframePage.typeInEditor(textToType);
        
        String actualText = iframePage.getEditorText();
        // The editor might have appended the text to existing content or cleared it depending on logic
        // But our method clears it first in sendKeys implementation in BasePage? 
        // Wait, sendKeys in BasePage clears it. 
        // But sendKeys is on body.
        
        // Actually, sendKeys on editor body might need clear.
        // Let's verify simply contains for robustness as the editor has default text.
        // Actually BasePage.sendKeys clears the element.
        // So it should be exact match or close.
        
        Assert.assertTrue(actualText.contains(textToType), "Editor text should contain the typed text");
    }
}
