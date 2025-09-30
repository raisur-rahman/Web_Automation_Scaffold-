package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    // TODO: fill these
    private static final By USERNAME = By.cssSelector("");        // e.g. #username
    private static final By PASSWORD = By.cssSelector("");        // e.g. #password
    private static final By LOGIN_BTN = By.cssSelector("");       // e.g. button[type=submit]
    private static final By FORGOT_PASSWORD_LINK = By.cssSelector(""); // e.g. a.forgot

    public LoginPage() {
        // pass a unique element that proves the page is open (fill later)
        super(LOGIN_BTN, "Login Page");
    }

    public void typeUsername(String value) {
        type(USERNAME, "Username", value);
    }

    public void typePassword(String value) {
        type(PASSWORD, "Password", value);
    }

    public void clickLogin() {
        click(LOGIN_BTN, "Login Button");
    }

    public ForgotPasswordPage clickForgotPassword() {
        click(FORGOT_PASSWORD_LINK, "Forgot Password link");
        return new ForgotPasswordPage();
    }

    /** One-call login flow */
    public void login(String user, String pass) {
        typeUsername(user);
        typePassword(pass);
        clickLogin();
    }
}
