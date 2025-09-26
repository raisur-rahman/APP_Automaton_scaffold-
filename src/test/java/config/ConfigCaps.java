package config;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.time.Duration;
import java.util.Objects;

public final class ConfigCaps {

    private ConfigCaps() {}

    /** Load capabilities from either a file path (-Dcaps.path or argument) or from classpath (resources/caps.json). */
    public static Caps load(String filePathOrNull) {
        // 1) If an explicit path is given (or -Dcaps.path is set), load from the filesystem
        String override = (filePathOrNull != null && !filePathOrNull.isBlank())
                ? filePathOrNull
                : System.getProperty("caps.path", "").trim();

        if (!override.isEmpty()) {
            try (Reader r = new FileReader(override)) {
                return new Gson().fromJson(r, Caps.class);
            } catch (IOException | JsonSyntaxException e) {
                throw new RuntimeException("Failed to load caps from file: " + override + " -> " + e.getMessage(), e);
            }
        }

        // 2) Otherwise, load from classpath: src/test/resources/caps.json or src/main/resources/caps.json
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream("caps.json")) {
            if (is == null) {
                throw new RuntimeException("caps.json not found on classpath. Place it in src/test/resources/ or pass -Dcaps.path=...");
            }
            try (Reader r = new InputStreamReader(is)) {
                return new Gson().fromJson(r, Caps.class);
            }
        } catch (IOException | JsonSyntaxException e) {
            throw new RuntimeException("Failed to load caps from classpath resource caps.json -> " + e.getMessage(), e);
        }
    }

    /** Convert the deserialized POJO into UiAutomator2Options. */
    public static UiAutomator2Options toOptions(Caps c) {
        Objects.requireNonNull(c, "Caps JSON is null");
        UiAutomator2Options opts = new UiAutomator2Options();

        // Core fields
        if (notBlank(c.platformName))   opts.setPlatformName(c.platformName);
        if (notBlank(c.automationName)) opts.setAutomationName(c.automationName);
        if (notBlank(c.deviceName))     opts.setDeviceName(c.deviceName);
        if (notBlank(c.udid))           opts.setUdid(c.udid);

        // App under test (either app file or package/activity)
        if (notBlank(c.appPath))        opts.setApp(c.appPath);
        if (notBlank(c.appPackage))     opts.setAppPackage(c.appPackage);
        if (notBlank(c.appActivity))    opts.setAppActivity(c.appActivity);

        // Timeouts & toggles
        int timeout = (c.newCommandTimeoutSec != null && c.newCommandTimeoutSec > 0) ? c.newCommandTimeoutSec : 180;
        opts.setNewCommandTimeout(Duration.ofSeconds(timeout));

        if (c.autoGrantPermissions != null) opts.setAutoGrantPermissions(c.autoGrantPermissions);
        if (c.autoAcceptAlerts != null)     opts.setCapability("autoAcceptAlerts", c.autoAcceptAlerts);
        if (c.noReset != null)              opts.setCapability("noReset", c.noReset);
        if (c.fullReset != null)            opts.setCapability("fullReset", c.fullReset); // generic capability

        return opts;
    }

    private static boolean notBlank(String s) { return s != null && !s.isBlank(); }

    /** POJO mapping for caps.json */
    public static class Caps {
        public String serverUrl;
        public String platformName;
        public String automationName;
        public String deviceName;
        public String udid;

        public String appPath;
        public String appPackage;
        public String appActivity;

        public Integer newCommandTimeoutSec;
        public Boolean autoGrantPermissions;
        public Boolean autoAcceptAlerts;
        public Boolean noReset;
        public Boolean fullReset;
    }
}
