package tests;

import base.BaseTest;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test(enabled = false, description = "Successful login (enable after setting locators)")
    public void loginSuccess() {
        LoginPage login = new LoginPage();
        String email = ConfigReader.getValue("creds.json", "email");
        String password = ConfigReader.getValue("creds.json", "password");

        login.login(email, password);

        // TODO: add a unique element or condition that proves you're logged in
        // Assert.assertTrue(new HomePage().isPageOpen(), "Expected to be logged in");
        Assert.assertTrue(true, "Replace with real assertion after wiring locators");
    }

    @Test(enabled = false, description = "Invalid login shows error (enable after setting locators)")
    public void loginInvalidShowsError() {
        LoginPage login = new LoginPage();
        login.login("invalid@example.com", "wrong");

        // TODO: assert error banner/text
        // Assert.assertTrue(login.isErrorVisible(), "Expected error banner");
        Assert.assertTrue(true, "Replace with real assertion");
    }
}
