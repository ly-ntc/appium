package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage extends BasePage{
    // HomePage.java
    public AndroidDriver getDriver() {
        return driver;
    }
    // Locators - verify these in Appium Inspector
    private By homeTab = AppiumBy.accessibilityId("Home");
    private By webTab = AppiumBy.accessibilityId("Webview");
    private By loginTab = AppiumBy.accessibilityId("Login");
    private By formsTab = AppiumBy.accessibilityId("Forms");
    private By swipeTab = AppiumBy.accessibilityId("Swipe");
    private By dragTab = AppiumBy.accessibilityId("Drag");


    // Check element displayed
    public boolean isHomeTabDisplayed() {
        return findElement(homeTab).isDisplayed();
    }

    public boolean isWebTabDisplayed() {
        return findElement(webTab).isDisplayed();
    }

    public boolean isLoginTabDisplayed() {
        return findElement(loginTab).isDisplayed();
    }

    public boolean isFormsTabDisplayed() {
        return findElement(formsTab).isDisplayed();
    }

    public boolean isSwipeTabDisplayed() {
        return findElement(swipeTab).isDisplayed();
    }

    public boolean isDragTabDisplayed() {
        return findElement(dragTab).isDisplayed();
    }


    // Navigation methods
    public void clickHomeTab() {
        findElement(homeTab).click();
    }

    public void clickWebTab() {
        findElement(webTab).click();
    }

    public void clickLoginTab() {
        findElement(loginTab).click();
    }

    public void clickFormsTab() {
        findElement(formsTab).click();
    }

    public void clickSwipeTab() {
        findElement(swipeTab).click();
    }

    public void clickDragTab() {
        findElement(dragTab).click();
    }

}
