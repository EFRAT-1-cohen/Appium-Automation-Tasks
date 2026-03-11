import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.example.TimerPage;
import org.junit.jupiter.api.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Task1 {
    private static UiAutomator2Options appOptions;
    private AndroidDriver appiumDriver;

    @BeforeAll
    public static void setupCapabilities() {
        appOptions = new UiAutomator2Options();
        appOptions.setDeviceName("emulator-5554");
        appOptions.setAutomationName("UiAutomator2");
        appOptions.setPlatformName("Android");
        appOptions.setPlatformVersion("9.0");
        appOptions.setAppPackage("com.google.android.deskclock");
        appOptions.setAppActivity("com.android.deskclock.DeskClock");
        appOptions.setNoReset(false);
        appOptions.setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void initializeDriver() throws MalformedURLException {
        appiumDriver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), appOptions);
    }

    @AfterEach
    public void tearDownDriver() {
        if (appiumDriver != null) {
            appiumDriver.quit();
        }
    }

    @Test
    public void verifyTimerFunctionality() throws InterruptedException {
        TimerPage timer = new TimerPage(appiumDriver);

        timer.navigateToTimer();
        Assertions.assertTrue(timer.isTimerPageLoaded(), "שגיאה: דף הטיימר לא נטען");

        timer.inputTimerValue();
        Assertions.assertEquals("00h 00m 31s", timer.getSetupTimeText(), "הספרות לא נקלטו כראוי");

        timer.startCountdown();
        Thread.sleep(30000);

        Assertions.assertEquals("1", timer.getCurrentCountdown(), "השעה לא התעדכנה לאחר 30 שניות");
    }
}