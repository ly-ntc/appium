package pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class HeadPage extends BasePage{
    private final By webdriverText =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"WEBDRIVER\")"
            );

    public String getWebdriverText() {
        return getText(webdriverText);
    }
}
