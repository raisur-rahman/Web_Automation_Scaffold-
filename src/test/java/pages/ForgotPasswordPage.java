package pages;

import org.openqa.selenium.By;

public class ForgotPasswordPage extends BasePage {

    // TODO: fill these
    private static final By EMAIL = By.cssSelector("");     // e.g. #email
    private static final By SUBMIT = By.cssSelector("");    // e.g. button[type=submit]
    private static final By SUCCESS = By.cssSelector("");   // e.g. .alert-success

    public ForgotPasswordPage() {
        // pass a unique element that proves the page is open (fill later)
        super(SUBMIT, "Forgot Password Page");
    }

    public void enterEmail(String email) {
        type(EMAIL, "Email", email);
    }

    public void submit() {
        click(SUBMIT, "Submit Reset");
    }

    public void requestReset(String email) {
        enterEmail(email);
        submit();
    }

    public boolean isSuccessVisible() {
        return isVisible(SUCCESS, "Success Message");
    }

    public String getSuccessText() {
        return getText(SUCCESS, "Success Message");
    }
}
