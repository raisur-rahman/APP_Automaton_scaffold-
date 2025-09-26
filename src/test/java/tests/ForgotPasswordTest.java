package tests;

import base.BaseTest;
import config.CredentialsStore;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ForgetPasswordPage;
import pages.LoginPage;

public class ForgotPasswordTest extends BaseTest {

    @Test
    public void forgotPassword_shouldAcceptValidEmail() {
        LoginPage login = stepOpenLogin();
        stepGoToForgot(login);

        String email = stepPickValidEmail();
        ForgetPasswordPage fp = stepOpenForgotPage();

        stepEnterEmail(fp, email);
        stepSubmit(fp);
        stepVerifyNoError(fp, email);
    }

    @Step("Open Login page")
    private LoginPage stepOpenLogin() {
        System.out.println("[TEST] Opening Login Page");
        return new LoginPage(getDriver());
    }

    @Step("Go to Forgot Password")
    private void stepGoToForgot(LoginPage login) {
        login.tapForgotPassword();
    }

    @Step("Pick a valid email from credentials.json")
    private String stepPickValidEmail() {
        var store = CredentialsStore.load(null);
        return store.anyValid().map(c -> c.email).orElse("user@example.com");
    }

    @Step("Ensure Forgot Password page is open")
    private ForgetPasswordPage stepOpenForgotPage() {
        ForgetPasswordPage fp = new ForgetPasswordPage(getDriver());
        Assert.assertTrue(fp.isOpen(), "Forgot Password page not visible");
        return fp;
    }

    @Step("Enter email: {email}")
    private void stepEnterEmail(ForgetPasswordPage fp, String email) {
        fp.enterEmail(email);
        Assert.assertTrue(fp.isSubmitEnabled(), "Submit should be enabled for valid email");
    }

    @Step("Tap Submit")
    private void stepSubmit(ForgetPasswordPage fp) {
        fp.tapSubmit();
        captureScreenshot("forgot_submit");
    }

    @Step("Verify no error message for {email}")
    private void stepVerifyNoError(ForgetPasswordPage fp, String email) {
        Assert.assertTrue(fp.isEmailValid(), "Valid email should not show error: " + email);
    }
}
