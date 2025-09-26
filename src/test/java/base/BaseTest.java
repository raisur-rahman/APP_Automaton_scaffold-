package base;

import config.ConfigCaps;
import config.ConfigCaps.Caps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BaseTest {

    protected AndroidDriver driver;
    private static final String SCREENSHOT_DIR = System.getProperty("user.dir") + "/screenshots";

    public AndroidDriver getDriver() { return driver; }

    @BeforeClass(alwaysRun = true)
    public void setUp(ITestContext context) throws MalformedURLException {
        // Load caps from classpath (resources/caps.json) or -Dcaps.path=<file>
        Caps caps = ConfigCaps.load(System.getProperty("caps.path", ""));
        UiAutomator2Options opts = ConfigCaps.toOptions(caps);

        String serverUrl = (caps.serverUrl == null || caps.serverUrl.isBlank())
                ? "http://127.0.0.1:4723"
                : caps.serverUrl;

        driver = new AndroidDriver(new URL(serverUrl), opts);
        context.setAttribute("driver", driver);

        // ensure screenshot dir exists
        new File(SCREENSHOT_DIR).mkdirs();

        System.out.println("[BaseTest] Driver started. serverUrl=" + serverUrl);
        Allure.addAttachment("Driver Setup", "serverUrl=" + serverUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void attachScreenshotOnFailure(ITestResult result) {
        if (driver == null || result.getStatus() != ITestResult.FAILURE) return;

        String method = result.getMethod().getMethodName();
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String fileName = method + "-" + ts + "-screenshot.png";
        File screenshotFile = new File(SCREENSHOT_DIR, fileName);

        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(method + " (screenshot)", new ByteArrayInputStream(png));
            Files.write(screenshotFile.toPath(), png);
            System.out.println("[BaseTest] Screenshot saved: " + screenshotFile.getAbsolutePath());
        } catch (Throwable t) {
            System.out.println("[BaseTest] ⚠ Failed to capture/attach screenshot: " + t.getMessage());
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
                System.out.println("[BaseTest] Driver quit successfully.");
            } catch (Exception e) {
                // Console output only, as you requested
                System.out.println("[BaseTest] ⚠ Error quitting driver: " + e.getMessage());
            }
        }
    }

    /** Optional: on-demand screenshot you can call inside tests */
    protected void captureScreenshot(String name) {
        if (driver == null) return;
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(name, new ByteArrayInputStream(png));
        } catch (Exception e) {
            System.out.println("[BaseTest] ⚠ Failed to capture screenshot: " + e.getMessage());
        }
    }
}
