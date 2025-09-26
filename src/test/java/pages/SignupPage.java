package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class SignupPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // ===== LOCATORS (placeholders — fill per app) =====
    private static final By HEADER_OR_UNIQUE_EL      = AppiumBy.xpath("");

    private static final By FIRST_NAME_FIELD         = AppiumBy.xpath("");
    private static final By LAST_NAME_FIELD          = AppiumBy.xpath("");
    private static final By EMAIL_FIELD              = AppiumBy.xpath("");
    private static final By PHONE_NUMBER_FIELD       = AppiumBy.xpath("");

    private static final By GENDER_DROPDOWN          = AppiumBy.xpath("");
    private static final By GENDER_MALE_OPTION       = AppiumBy.xpath("");
    private static final By GENDER_FEMALE_OPTION     = AppiumBy.xpath("");
    private static final By GENDER_OTHER_OPTION      = AppiumBy.xpath("");

    private static final By DOB_OPENER               = AppiumBy.xpath("");
    private static final By DOB_YEAR_PICKER          = AppiumBy.xpath("");
    private static final By DOB_MONTH_PICKER         = AppiumBy.xpath("");
    private static final By DOB_DAY_PICKER           = AppiumBy.xpath("");

    private static final By COUNTRY_DROPDOWN         = AppiumBy.xpath("");
    private static final By COUNTRY_SEARCH_FIELD     = AppiumBy.xpath("");  // optional
    // You can build a dynamic country option like: AppiumBy.androidUIAutomator("new UiSelector().description(\"" + countryName + "\")")

    private static final By PASSWORD_FIELD           = AppiumBy.xpath("");
    private static final By CONFIRM_PASSWORD_FIELD   = AppiumBy.xpath("");

    private static final By NEWSLETTER_CHECKBOX      = AppiumBy.xpath("");
    private static final By TNC_CHECKBOX             = AppiumBy.xpath("");

    private static final By SIGNUP_BUTTON            = AppiumBy.accessibilityId("");
    private static final By GOOGLE_BUTTON            = AppiumBy.accessibilityId("");
    private static final By APPLE_BUTTON             = AppiumBy.accessibilityId("");
    private static final By LOGIN_REDIRECT_BUTTON    = AppiumBy.accessibilityId("");

    private static final By TNC_LINK                 = AppiumBy.xpath("");
    private static final By PRIVACY_POLICY_LINK      = AppiumBy.xpath("");

    public SignupPage(AndroidDriver driver) {
        this(driver, 15);
    }

    public SignupPage(AndroidDriver driver, int waitSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitSeconds));
    }

    // ---------- Page Guard ----------
    public boolean isOpen() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(HEADER_OR_UNIQUE_EL));
            System.out.println("[PAGE] Signup Page opened successfully");
            return true;
        } catch (Exception e) {
            System.out.println("[ERROR] Signup Page not loaded: " + e.getMessage());
            return false;
        }
    }

    // ---------- Text Inputs ----------
    public void enterFirstName(String fName) {
        type(FIRST_NAME_FIELD, fName, "first name", "next");
    }

    public void enterLastName(String lName) {
        type(LAST_NAME_FIELD, lName, "last name", "next");
    }

    public void enterEmail(String email) {
        type(EMAIL_FIELD, email, "email", "next");
    }

    public void enterPhoneNumber(String number) {
        type(PHONE_NUMBER_FIELD, number, "phone number", "next");
    }

    public void enterPassword(String password) {
        type(PASSWORD_FIELD, password, "password", "next");
    }

    public void confirmPassword(String password) {
        type(CONFIRM_PASSWORD_FIELD, password, "confirm password", "done");
    }

    // ---------- Gender ----------
    public void selectGenderMale()   { selectGender(GENDER_MALE_OPTION, "Male"); }
    public void selectGenderFemale() { selectGender(GENDER_FEMALE_OPTION, "Female"); }
    public void selectGenderOther()  { selectGender(GENDER_OTHER_OPTION, "Other"); }

    private void selectGender(By option, String label) {
        if (isLocatorPresent(GENDER_DROPDOWN)) {
            wait.until(ExpectedConditions.elementToBeClickable(GENDER_DROPDOWN)).click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
        System.out.println("[ACTION] Selected gender: " + label);
    }

    // ---------- Date of Birth ----------
    public void selectDOB(String year, String monthLabel, String dayLabel) {
        wait.until(ExpectedConditions.elementToBeClickable(DOB_OPENER)).click();

        if (isLocatorPresent(DOB_MONTH_PICKER)) {
            wait.until(ExpectedConditions.elementToBeClickable(DOB_MONTH_PICKER)).click();
            By dynMonth = AppiumBy.xpath(""); // fill dynamic month locator using monthLabel
            wait.until(ExpectedConditions.elementToBeClickable(dynMonth)).click();
        }

        if (isLocatorPresent(DOB_YEAR_PICKER)) {
            wait.until(ExpectedConditions.elementToBeClickable(DOB_YEAR_PICKER)).click();
            By dynYear = AppiumBy.xpath(""); // fill dynamic year locator using year
            wait.until(ExpectedConditions.elementToBeClickable(dynYear)).click();
        }

        By dynDay = AppiumBy.xpath(""); // fill dynamic day locator using dayLabel/year/month
        wait.until(ExpectedConditions.elementToBeClickable(dynDay)).click();

        System.out.println("[ACTION] Selected DOB → " + dayLabel + " " + monthLabel + " " + year);
    }

    // ---------- Country ----------
    public void selectCountry(String countryName) {
        wait.until(ExpectedConditions.elementToBeClickable(COUNTRY_DROPDOWN)).click();

        if (isLocatorPresent(COUNTRY_SEARCH_FIELD)) {
            WebElement search = wait.until(ExpectedConditions.elementToBeClickable(COUNTRY_SEARCH_FIELD));
            search.clear();
            search.sendKeys(countryName);
        } else {
            // Alternative scroll approach (uncomment when needed)
            // driver.findElement(AppiumBy.androidUIAutomator(
            //     "new UiScrollable(new UiSelector().scrollable(true))" +
            //     ".scrollIntoView(new UiSelector().description(\"" + countryName + "\"))"
            // ));
        }

        By option = AppiumBy.xpath(""); // fill dynamic country option (e.g., content-desc == countryName)
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();

        System.out.println("[ACTION] Selected country: " + countryName);
    }

    // ---------- Consent ----------
    public void acceptNewsletter() {
        wait.until(ExpectedConditions.elementToBeClickable(NEWSLETTER_CHECKBOX)).click();
        System.out.println("[ACTION] Accepted newsletter subscription");
    }

    public void acceptTerms() {
        wait.until(ExpectedConditions.elementToBeClickable(TNC_CHECKBOX)).click();
        System.out.println("[ACTION] Accepted terms & conditions");
    }

    // ---------- Submit / Social / Links ----------
    public boolean isSignupButtonEnabled() {
        try {
            boolean enabled = wait.until(ExpectedConditions.elementToBeClickable(SIGNUP_BUTTON)).isEnabled();
            System.out.println("[CHECK] Signup button enabled: " + enabled);
            return enabled;
        } catch (Exception e) {
            return false;
        }
    }

    public void tapSignup() {
        wait.until(ExpectedConditions.elementToBeClickable(SIGNUP_BUTTON)).click();
        System.out.println("[ACTION] Clicked Signup button");
    }

    public void tapGoogleSignup() {
        wait.until(ExpectedConditions.elementToBeClickable(GOOGLE_BUTTON)).click();
        System.out.println("[ACTION] Clicked Google signup");
    }

    public void tapAppleSignup() {
        wait.until(ExpectedConditions.elementToBeClickable(APPLE_BUTTON)).click();
        System.out.println("[ACTION] Clicked Apple signup");
    }

    public void tapLoginRedirect() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_REDIRECT_BUTTON)).click();
        System.out.println("[ACTION] Clicked redirect to Login");
    }

    public void tapTnCLink() {
        wait.until(ExpectedConditions.elementToBeClickable(TNC_LINK)).click();
        System.out.println("[ACTION] Opened Terms & Conditions");
    }

    public void tapPrivacyPolicyLink() {
        wait.until(ExpectedConditions.elementToBeClickable(PRIVACY_POLICY_LINK)).click();
        System.out.println("[ACTION] Opened Privacy Policy");
    }

    // ---------- Helpers ----------
    private void type(By locator, String text, String label, String editorAction) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(locator));
        field.click();
        field.clear();
        field.sendKeys(text);
        // Move focus if action is provided (Android IME)
        if (editorAction != null && !editorAction.isBlank()) {
            driver.executeScript("mobile: performEditorAction", Map.of("action", editorAction));
        }
        System.out.println("[ACTION] Entered " + label + ": " + (label.toLowerCase().contains("password") ? "<hidden>" : text));
    }

    private boolean isLocatorPresent(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
