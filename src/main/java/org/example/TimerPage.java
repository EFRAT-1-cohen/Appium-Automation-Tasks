package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class TimerPage {
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc=\"Timer\"]")
    private WebElement tabTimer;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.google.android.deskclock:id/timer_setup_digit_3\"]")
    private WebElement btnDigit3;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.google.android.deskclock:id/timer_setup_digit_1\"]")
    private WebElement btnDigit1;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_time")
    private WebElement displaySetupTime;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Start\"]")
    private WebElement btnStartTimer;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_text")
    private WebElement remainingTimeDisplay;

    public TimerPage(AndroidDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void navigateToTimer() {
        tabTimer.click();
    }

    public boolean isTimerPageLoaded() {
        return btnDigit1.isDisplayed();
    }

    public void inputTimerValue() {
        btnDigit3.click();
        btnDigit1.click();
    }

    public String getSetupTimeText() {
        return displaySetupTime.getText();
    }

    public void startCountdown() {
        btnStartTimer.click();
    }

    public String getCurrentCountdown() {
        return remainingTimeDisplay.getText();
    }
}