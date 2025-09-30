package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LandingPage;

public class LandingPageTest extends BaseTest {

        @Test(description = "Page title should not be empty (generic)")
        public void titleNotEmpty() {
        String title = browser().getDriver().getTitle();
        Assert.assertTrue(title != null && !title.isBlank(), "Expected non-empty page title");
        }

        @Test(description = "URL should be reachable and start with http/https (generic)")
        public void urlLooksValid() {
        String url = browser().getDriver().getCurrentUrl();
            assert url != null;
            Assert.assertTrue(url.startsWith("http"), "Expected http(s) URL, got: " + url);
    }
}