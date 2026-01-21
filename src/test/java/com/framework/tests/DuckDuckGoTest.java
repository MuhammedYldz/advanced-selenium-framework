package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.DuckDuckGoPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * This test verifies the search functionality on DuckDuckGo.
 */
public class DuckDuckGoTest extends BaseTest {

    @Test(description = "Verify DuckDuckGo Search functionality")
    public void testSearch() {
        DuckDuckGoPage ddgPage = new DuckDuckGoPage();
        
        ddgPage.searchFor("Selenium Framework");
        
        String title = ddgPage.getTitleAfterSearch("Selenium Framework");
        Assert.assertTrue(title.contains("Selenium Framework"), "Title should contain search query");
    }
}
