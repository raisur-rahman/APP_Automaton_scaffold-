package tests;

import base.BaseTest;
import config.CredentialsStore;
import config.CredentialsStore.Cred;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void login_shouldAuthenticateUser() {
        Cred creds = stepLoadValidCreds();

        LoginPage page = stepOpenLogin();
        Assert.assertTrue(page.isOpen(), "Login page not visible");

        stepLogin(page, creds.email, creds.password, true);
        stepVerifyLogin(page);
    }

    @Step("Open Login page")
    private LoginPage stepOpenLogin() {
        System.out.println("[TEST] Opening Login Page");
        return new LoginPage(getDriver());
    }

    @Step("Load valid credentials from credentials.json")
    private Cred stepLoadValidCreds() {
        var store = CredentialsStore.load(null);
        return store.getValidByLabel("default")
                .orElseGet(() -> store.anyValid().orElseThrow(() ->
                        new AssertionError("No valid credentials in credentials.json")));
    }

    @Step("Login with email and password (rememberMe={rememberMe})")
    private void stepLogin(LoginPage page, String email, String password, boolean rememberMe) {
        page.login(email, password, rememberMe);
        captureScreenshot("login_submit");
    }

    @Step("Verify login success (generic dashboard indicator)")
    private void stepVerifyLogin(LoginPage page) {
        Assert.assertTrue(page.isLoginSuccessful(), "Login did not reach dashboard/home indicator");
    }
}
