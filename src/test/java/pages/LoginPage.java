package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class LoginPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // ===== LOCATORS (placeholders — fill per app) =====
    private static final By HEADER_OR_UNIQUE_EL   = AppiumBy.xpath("");
    private static final By EMAIL_FIELD           = AppiumBy.xpath("");
    private static final By PASSWORD_FIELD        = AppiumBy.xpath("");
    private static final By SHOW_PASSWORD_BUTTON  = AppiumBy.xpath("");
    private static final By REMEMBER_ME_CHECKBOX  = AppiumBy.xpath("");
    private static final By LOGIN_BUTTON          = AppiumBy.xpath("");
    private static final By GOOGLE_BUTTON         = AppiumBy.accessibilityId("");
    private static final By SIGNUP_BUTTON         = AppiumBy.accessibilityId("");
    private static final By FORGOT_PASSWORD_BTN   = AppiumBy.accessibilityId("");
    private static final By DASHBOARD_INDICATOR   = AppiumBy.xpath("");

    public LoginPage(AndroidDriver driver) {
        this(driver, 10);
    }

    public LoginPage(AndroidDriver driver, int waitSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));
    }

    public boolean isOpen() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_OR_UNIQUE_EL));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(EMAIL_FIELD));
        field.click(); field.clear(); field.sendKeys(email);
        driver.executeScript("mobile: performEditorAction", Map.of("action", "next"));
        System.out.println("[ACTION] Entered email: " + email);
    }

    public void enterPassword(String password) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(PASSWORD_FIELD));
        field.click(); field.clear(); field.sendKeys(password);
        driver.executeScript("mobile: performEditorAction", Map.of("action", "done"));
        System.out.println("[ACTION] Entered password");
    }

    public void tapShowPassword() {
        wait.until(ExpectedConditions.elementToBeClickable(SHOW_PASSWORD_BUTTON)).click();
        System.out.println("[ACTION] Password visibility toggled");
    }

    public void tapRememberMe() {
        wait.until(ExpectedConditions.elementToBeClickable(REMEMBER_ME_CHECKBOX)).click();
        System.out.println("[ACTION] Tapped Remember Me");
    }

    public void tapLoginButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON));
        if (btn.isEnabled()) {
            btn.click();
            System.out.println("[ACTION] Clicked Login");
        } else {
            System.out.println("[ACTION] Login button not enabled");
        }
    }

    public boolean isLoginSuccessful() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(DASHBOARD_INDICATOR)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginFailed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void tapForgotPassword() {
        wait.until(ExpectedConditions.elementToBeClickable(FORGOT_PASSWORD_BTN)).click();
        System.out.println("[ACTION] Tapped Forgot Password");
    }

    public void tapSignup() {
        wait.until(ExpectedConditions.elementToBeClickable(SIGNUP_BUTTON)).click();
        System.out.println("[ACTION] Tapped Sign Up");
    }

    public void tapContinueWithGoogle() {
        wait.until(ExpectedConditions.elementToBeClickable(GOOGLE_BUTTON)).click();
        System.out.println("[ACTION] Tapped Continue with Google");
    }

    // -------- Convenience using JSON creds (from tests) --------
    public void login(String email, String password, boolean rememberMe) {
        if (rememberMe) tapRememberMe();
        enterEmail(email);
        enterPassword(password);
        tapLoginButton();
    }
}
