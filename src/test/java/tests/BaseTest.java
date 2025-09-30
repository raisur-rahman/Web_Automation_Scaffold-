package base;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import utils.ConfigReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected Browser browser;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        String baseUrl = ConfigReader.getValue("appsettings.json", "baseUrl");

        browser = AqualityServices.getBrowser();

        browser.maximize();
        browser.goTo(baseUrl);
        browser.waitForPageToLoad();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (AqualityServices.isBrowserStarted()) {
            AqualityServices.getBrowser().quit();
        }
    }

    protected Browser browser() {
        return browser;
    }
}
