package driver;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;
import java.time.Duration;
public class DriverManager {
    private static AndroidDriver driver;

    public static AndroidDriver getDriver() {
        return driver;
    }

    public static void createDriver() {

        try {
            UiAutomator2Options options =
                    new UiAutomator2Options();

            options.setPlatformName(
                    ConfigReader.getProperty("platform.name"));

            options.setAutomationName(
                    ConfigReader.getProperty("automation.name"));

            options.setDeviceName(
                    ConfigReader.getProperty("device.name"));

            options.setAppPackage(
                    ConfigReader.getProperty("app.package"));

            options.setAppActivity(
                    ConfigReader.getProperty("app.activity"));

            options.setAutoGrantPermissions(true);

            String udid = ConfigReader.getProperty("udid");

            if (!udid.isBlank()) {
                options.setUdid(udid);
            }

            driver = new AndroidDriver(
                    new URL(ConfigReader.getProperty(
                            "appium.server.url")),
                    options
            );

            driver.manage().timeouts()
                    .implicitlyWait(Duration.ZERO);

            System.out.println("Appium Driver initialized!");

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to initialize Appium Driver", e);
        }
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;

            System.out.println("Appium Driver closed!");
        }
    }
}
