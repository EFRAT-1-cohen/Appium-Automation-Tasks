import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.example.SettingPage;
import org.junit.jupiter.api.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Task2 {
    private static UiAutomator2Options capsOptions;
    private AndroidDriver mainDriver;

    @BeforeAll
    public static void setCapabilities() {
        capsOptions = new UiAutomator2Options();
        capsOptions.setDeviceName("emulator-5554");
        capsOptions.setAutomationName("UiAutomator2");
        capsOptions.setPlatformName("Android");
        capsOptions.setPlatformVersion("9.0");
        capsOptions.setAppPackage("com.android.settings");
        capsOptions.setAppActivity("com.android.settings.Settings");
        capsOptions.setNoReset(false);
        capsOptions.setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void setUpDriver() throws MalformedURLException {
        mainDriver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capsOptions);
    }

    @AfterEach
    public void tearDown() {
        if (mainDriver != null) {
            mainDriver.quit();
        }
    }

    @Test
    public void verifyAboutDevicePage() {
        SettingPage settings = new SettingPage(mainDriver);

        settings.scrollAndSelectSystem();
        Assertions.assertTrue(settings.isSystemPageDisplayed(), "דף System לא נטען כנדרש");

        settings.clickAboutEmulatedDevice();
        Assertions.assertTrue(settings.isAboutDevicePageDisplayed(), "דף About emulated device לא עלה בהצלחה");
    }
}