package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SettingPage {
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"System\"]")
    private WebElement headerSystem;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"About emulated device\"]")
    private WebElement headerAboutDevice;

    private AndroidDriver driverInstance;

    public SettingPage(AndroidDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        this.driverInstance = driver;
    }

    public void scrollAndSelectSystem() {
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                + "new UiSelector().text(\"" + Setting.SYSTEM.getDisplayName() + "\"));";
        WebElement systemMenu = driverInstance.findElement(AppiumBy.androidUIAutomator(scrollCommand));
        systemMenu.click();
    }

    public boolean isSystemPageDisplayed() {
        return headerSystem.isDisplayed();
    }

    public void clickAboutEmulatedDevice() {
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                + "new UiSelector().text(\"" + Setting.ABOUT_EMULATED_DEVICE.getDisplayName() + "\"));";
        WebElement aboutItem = driverInstance.findElement(AppiumBy.androidUIAutomator(scrollCommand));
        aboutItem.click();
    }

    public boolean isAboutDevicePageDisplayed() {
        return headerAboutDevice.isDisplayed();
    }
}