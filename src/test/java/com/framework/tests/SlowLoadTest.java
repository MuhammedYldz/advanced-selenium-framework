package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.HerokuAppDynamicLoadingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SlowLoadTest extends BaseTest {

    @Test(description = "Verify Slow Loading Page (Explicit Wait)")
    public void testSlowLoading() {
        HerokuAppDynamicLoadingPage loadingPage = new HerokuAppDynamicLoadingPage();
        loadingPage.navigateToPage();
        
        loadingPage.startLoading();
        // The getFinishText method internally uses the BasePage's getText which waits for visibility
        // This implicitly tests if the framework waits long enough
        String finishText = loadingPage.getFinishText();
        
        Assert.assertEquals(finishText, "Hello World!", "Finish text should match after loading");
    }
}
