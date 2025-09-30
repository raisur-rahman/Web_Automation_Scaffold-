package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.*;
import aquality.selenium.forms.Form;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;
import java.util.List;

public abstract class BasePage extends Form {

    protected BasePage(By uniqueLocator, String name) {
        super(uniqueLocator, name);
    }

    // ---------- element factories ----------
    protected ILabel label(By locator, String name) {
        return AqualityServices.getElementFactory().getLabel(locator, name);
    }
    protected ITextBox textBox(By locator, String name) {
        return AqualityServices.getElementFactory().getTextBox(locator, name);
    }
    protected IButton button(By locator, String name) {
        return AqualityServices.getElementFactory().getButton(locator, name);
    }
    protected ILink link(By locator, String name) {
        return AqualityServices.getElementFactory().getLink(locator, name);
    }
    protected ICheckBox checkBox(By locator, String name) {
        return AqualityServices.getElementFactory().getCheckBox(locator, name);
    }
    protected IComboBox comboBox(By locator, String name) {
        return AqualityServices.getElementFactory().getComboBox(locator, name);
    }

    // ---------- core actions ----------
    @Step("Click '{name}'")
    protected void click(By locator, String name) {
        waitClickable(locator, name, 10);
        label(locator, name).click();
    }

    @Step("Type into '{name}' -> {text}")
    protected void type(By locator, String name, String text) {
        ITextBox tb = textBox(locator, name);
        waitVisible(locator, name, 10);
        tb.clearAndType(text);
    }

    @Step("Clear '{name}'")
    protected void clear(By locator, String name) {
        ITextBox tb = textBox(locator, name);
        waitVisible(locator, name, 10);
        tb.clear();
    }

    @Step("Get text from '{name}'")
    protected String getText(By locator, String name) {
        waitVisible(locator, name, 10);
        return label(locator, name).getText();
    }

    @Step("Get attribute '{attr}' from '{name}'")
    protected String getAttr(By locator, String name, String attr) {
        waitVisible(locator, name, 10);
        return label(locator, name).getAttribute(attr);
    }

    // ---------- waits & states ----------
    @Step("Wait visible: '{name}' (timeout {timeoutSec}s)")
    protected boolean waitVisible(By locator, String name, long timeoutSec) {
        return label(locator, name).state().waitForDisplayed(Duration.ofSeconds(timeoutSec));
    }

    @Step("Wait clickable: '{name}' (timeout {timeoutSec}s)")
    protected void waitClickable(By locator, String name, long timeoutSec) {
        // In Aquality 4.x this returns void
        label(locator, name).state().waitForClickable(Duration.ofSeconds(timeoutSec));
    }

    // Optional helper if you want a boolean-style “isClickable”:
    protected boolean isClickable(By locator, String name, long timeoutSec) {
        try {
            label(locator, name).state().waitForClickable(Duration.ofSeconds(timeoutSec));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Wait disappear: '{name}' (timeout {timeoutSec}s)")
    protected boolean waitDisappear(By locator, String name, long timeoutSec) {
        return label(locator, name).state().waitForNotDisplayed(Duration.ofSeconds(timeoutSec));
    }

    @Step("Is displayed: '{name}'")
    protected boolean isVisible(By locator, String name) {
        return label(locator, name).state().isDisplayed();
    }

    // ---------- scrolling & JS helpers ----------
    @Step("Scroll into view: '{name}'")
    protected void scrollIntoView(By locator, String name) {
        ILabel el = label(locator, name);
        ((JavascriptExecutor) AqualityServices.getBrowser().getDriver())
                .executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", el.getElement());
    }

    @Step("JS click: '{name}'")
    protected void jsClick(By locator, String name) {
        ILabel el = label(locator, name);
        ((JavascriptExecutor) AqualityServices.getBrowser().getDriver())
                .executeScript("arguments[0].click();", el.getElement());
    }

    // ---------- collections ----------
    protected <T extends IElement> List<T> findAll(By locator, ElementType type) {
        return AqualityServices.getElementFactory().findElements(locator, type);
    }

    // ---------- dropdowns ----------
    @Step("Select '{visibleText}' from '{name}'")
    protected void selectByText(By locator, String name, String visibleText) {
        IComboBox combo = comboBox(locator, name);
        waitVisible(locator, name, 10);
        combo.selectByText(visibleText);
    }

    // public guard for tests if needed
    public boolean isPageOpen() {
        return state().isDisplayed();
    }
}
