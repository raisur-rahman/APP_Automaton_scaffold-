package tests;

import base.BaseTest;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.OnboardPage;

public class OpenAppTest extends BaseTest {

    @Test
    public void verifyOnboardScreenElements() {
        OnboardPage onboard = stepOpenOnboard();
        Assert.assertTrue(onboard.isOpen(), "Onboard page did not open.");
        stepVerifyLogo(onboard);
        stepChangeLanguage(onboard);
        stepChangeLanguageToEnglish(onboard);
        stepVerifySlides(onboard);
        stepGoToLoginFromGetStarted(onboard);
    }

    @Step("Open Onboard page")
    private OnboardPage stepOpenOnboard() {
        System.out.println("[TEST] Opening Onboard Page");
        return new OnboardPage(getDriver());
    }

    @Step("Verify app logo is visible")
    private void stepVerifyLogo(OnboardPage onboard) {
        System.out.println("[TEST] Checking app logo");
        Assert.assertTrue(onboard.isLogoVisible(), "App logo not visible.");
    }

    @Step("Change language and verify")
    private void stepChangeLanguage(OnboardPage onboard) {
        System.out.println("[TEST] Changing app language (generic toggle)");
        Assert.assertTrue(onboard.isLanguageChanged(), "Language change not reflected.");
    }

    @Step("Change language to English and verify")
    private void stepChangeLanguageToEnglish(OnboardPage onboard) {
        System.out.println("[TEST] Switching language to English");
        Assert.assertTrue(onboard.isLanguageEnglish(), "Language change to English not reflected.");
    }

    @Step("Swipe through slides and verify banners")
    private void stepVerifySlides(OnboardPage onboard) {
        System.out.println("[TEST] Checking slide banners");
        Assert.assertTrue(onboard.areSlidesWorking(), "Slides are not working correctly.");
    }

    @Step("Go to Login from Get Started button")
    private void stepGoToLoginFromGetStarted(OnboardPage onboard) {
        System.out.println("[TEST] Clicking Get Started");
        onboard.goToLoginFromGetStarted();
        Assert.assertTrue(new LoginPage(getDriver()).isOpen(), "Login page not opened via Get Started.");
    }
}
