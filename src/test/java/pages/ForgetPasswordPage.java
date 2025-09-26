package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgetPasswordPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // ===== LOCATORS (placeholders — fill per app) =====
    private static final By EMAIL_FIELD        = AppiumBy.xpath("");
    private static final By SUBMIT_BUTTON      = AppiumBy.accessibilityId("");
    private static final By HEADER_OR_UNIQUE_EL= AppiumBy.accessibilityId("");
    private static final By ERROR_VIEW         = AppiumBy.xpath("");

    public ForgetPasswordPage(AndroidDriver driver) {
        this(driver, 10);
    }

    public ForgetPasswordPage(AndroidDriver driver, int waitSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));
    }

    /** Returns true if the page header/unique element is visible. */
    public boolean isOpen() {
        try {
            return wait.until(ExpectedConditions
                    .visibilityOfElementLocated(HEADER_OR_UNIQUE_EL)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Types the email into the email field. */
    public void enterEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(EMAIL_FIELD));
        field.click();
        field.clear();
        field.sendKeys(email);
        System.out.println("[ACTION] Entered email: " + email);
    }

    /** Returns true if the submit button is currently enabled. */
    public boolean isSubmitEnabled() {
        try {
            return wait.until(ExpectedConditions
                    .visibilityOfElementLocated(SUBMIT_BUTTON)).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    /** Taps the submit button. */
    public void tapSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(SUBMIT_BUTTON)).click();
        System.out.println("[ACTION] Clicked Submit");
    }

    /** Returns true if an error view is present (generic “invalid email” indicator). */
    public boolean isEmailInvalid() {
        try {
            return wait.until(ExpectedConditions
                    .presenceOfElementLocated(ERROR_VIEW)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Treat “no error message” within wait as valid. */
    public boolean isEmailValid() {
        try {
            // If ERROR_VIEW becomes present, it's invalid
            wait.until(ExpectedConditions.presenceOfElementLocated(ERROR_VIEW));
            return false;
        } catch (Exception ignore) {
            // ERROR_VIEW not found in time → consider valid
            return true;
        }
    }
}
