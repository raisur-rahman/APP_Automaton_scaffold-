package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OnboardPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // ===== LOCATORS (placeholders — fill per app) =====
    private static final By HEADER_OR_UNIQUE_EL   = AppiumBy.xpath("");
    private static final By APP_LOGO              = AppiumBy.xpath("");
    private static final By LANGUAGE_TOGGLE       = AppiumBy.xpath("");
    private static final By LANGUAGE_ENGLISH_OPT  = AppiumBy.xpath("");
    private static final By SLIDES_CONTAINER      = AppiumBy.xpath("");
    private static final By GET_STARTED_BUTTON    = AppiumBy.xpath("");

    public OnboardPage(AndroidDriver driver) {
        this(driver, 10);
    }

    public OnboardPage(AndroidDriver driver, int waitSeconds) {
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

    public boolean isLogoVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(APP_LOGO)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLanguageChanged() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(LANGUAGE_TOGGLE)).click();
            // add any visual/text assertion you use for language feedback
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLanguageEnglish() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(LANGUAGE_ENGLISH_OPT)).click();
            // add any visual/text assertion you use for English confirmation
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areSlidesWorking() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(SLIDES_CONTAINER));
            // implement your swipe logic here when locators are set
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void goToLoginFromGetStarted() {
        wait.until(ExpectedConditions.elementToBeClickable(GET_STARTED_BUTTON)).click();
    }
}
