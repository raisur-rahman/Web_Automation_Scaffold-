package tests;

import base.BaseTest;
import utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ForgotPasswordPage;
import pages.LoginPage;

public class ForgotPasswordTests extends BaseTest {

    @Test(enabled = false, description = "Forgot password flow (enable after setting locators)")
    public void canRequestPasswordReset() {
        LoginPage login = new LoginPage();
        ForgotPasswordPage forgot = login.clickForgotPassword();

        String email = ConfigReader.getValue("creds.json", "email");
        forgot.requestReset(email);

        // TODO: assert success banner is visible or text matches
        // Assert.assertTrue(forgot.isSuccessVisible(), "Expected success message");
        // Assert.assertTrue(forgot.getSuccessText().contains("email"), "Expected message to mention email");
        Assert.assertTrue(true, "Replace with real assertion");
    }
}
