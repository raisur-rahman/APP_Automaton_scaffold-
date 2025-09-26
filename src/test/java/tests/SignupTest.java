package tests;

import base.BaseTest;
import com.google.gson.Gson;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignupPage;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;

public class SignupTest extends BaseTest {

    @Test
    public void signup_shouldRegisterUser() {
        Map<String, String> data = stepLoadSignupData("signup_data.json");

        SignupPage page = stepOpenSignup();
        Assert.assertTrue(page.isOpen(), "Signup page not visible");

        stepEnterName(page, data.getOrDefault("firstName", "John"), data.getOrDefault("lastName", "Doe"));
        stepEnterEmail(page, data.getOrDefault("email", "user+auto@example.com"));
        stepEnterPhone(page, data.getOrDefault("phone", "01700000000"));
        stepSelectGender(page, data.getOrDefault("gender", "other"));
        stepPickDOB(page, data.get("dobYear"), data.get("dobMonthLabel"), data.get("dobDayLabel"));
        stepSelectCountry(page, data.get("country"));
        stepSetPasswords(page, data.getOrDefault("password", "P@ssw0rd123"),
                data.getOrDefault("passwordConfirm", data.getOrDefault("password", "P@ssw0rd123")));
        stepAcceptTerms(page);
        stepSubmit(page);
    }

    @Step("Open Signup page")
    private SignupPage stepOpenSignup() {
        System.out.println("[TEST] Opening Signup Page");
        return new SignupPage(getDriver());
    }

    @Step("Enter first and last name")
    private void stepEnterName(SignupPage page, String firstName, String lastName) {
        page.enterFirstName(firstName);
        page.enterLastName(lastName);
    }

    @Step("Enter email")
    private void stepEnterEmail(SignupPage page, String email) {
        page.enterEmail(email);
    }

    @Step("Enter phone number")
    private void stepEnterPhone(SignupPage page, String phone) {
        page.enterPhoneNumber(phone);
    }

    @Step("Select gender = {gender}")
    private void stepSelectGender(SignupPage page, String gender) {
        switch (gender.toLowerCase()) {
            case "male":   page.selectGenderMale(); break;
            case "female": page.selectGenderFemale(); break;
            default:       page.selectGenderOther();
        }
    }

    @Step("Pick DOB (if provided)")
    private void stepPickDOB(SignupPage page, String year, String monthLabel, String dayLabel) {
        if (year != null && monthLabel != null && dayLabel != null) {
            page.selectDOB(year, monthLabel, dayLabel);
        }
    }

    @Step("Select country (if provided)")
    private void stepSelectCountry(SignupPage page, String country) {
        if (country != null && !country.isBlank()) {
            page.selectCountry(country);
        }
    }

    @Step("Set and confirm passwords")
    private void stepSetPasswords(SignupPage page, String password, String confirm) {
        page.enterPassword(password);
        page.confirmPassword(confirm);
    }

    @Step("Accept Terms & Conditions")
    private void stepAcceptTerms(SignupPage page) {
        page.acceptTerms();
        // page.acceptNewsletter(); // enable if your app needs it
    }

    @Step("Submit Signup")
    private void stepSubmit(SignupPage page) {
        Assert.assertTrue(page.isSignupButtonEnabled(), "Sign Up button should be enabled");
        page.tapSignup();
        captureScreenshot("signup_submit");
        System.out.println("[TEST] Signup flow submitted.");
    }

    private Map<String, String> stepLoadSignupData(String resourceName) {
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(resourceName)) {
            if (is == null) throw new IllegalStateException(resourceName + " not found in classpath");
            return new Gson().fromJson(new InputStreamReader(is), Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load " + resourceName + ": " + e.getMessage(), e);
        }
    }
}
