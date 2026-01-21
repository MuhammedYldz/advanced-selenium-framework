package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.HerokuAppScrollPage;
import com.framework.pages.HerokuAppWindowsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ScrollAndTabTest extends BaseTest {

    @Test(description = "Verify Scroll Functionality")
    public void testScroll() {
        HerokuAppScrollPage scrollPage = new HerokuAppScrollPage();
        scrollPage.navigateToPage();
        
        scrollPage.scrollToTable();
        Assert.assertTrue(scrollPage.isTableDisplayed(), "Table should be visible after scrolling");
    }

    @Test(description = "Verify Tab Management")
    public void testTabManagement() {
        HerokuAppWindowsPage windowsPage = new HerokuAppWindowsPage();
        windowsPage.navigateToPage();
        
        String originalHandle = windowsPage.getCurrentHandle();
        windowsPage.openNewWindow();
        windowsPage.switchToNewTab();
        
        Assert.assertEquals(windowsPage.getNewWindowText(), "New Window", "New window text should match");
        
        windowsPage.switchToOriginalTab(originalHandle);
        Assert.assertEquals(windowsPage.getCurrentHandle(), originalHandle, "Should be back to original tab");
    }
}
