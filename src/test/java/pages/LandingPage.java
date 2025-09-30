package pages;

import org.openqa.selenium.By;

public class LandingPage extends BasePage {

    private static final By HEADER = By.xpath("");

    public LandingPage() {
        super(HEADER, "Landing Page");
    }

    public boolean isHeaderVisible() {
        return isVisible(HEADER, "Header");
    }

    public String getHeaderText() {
        return getText(HEADER, "Header");
    }
}
