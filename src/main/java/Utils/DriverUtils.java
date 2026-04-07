package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for managing WebDriver instances.
 * Uses ThreadLocal to support parallel test execution.
 * Provides methods to initialize, retrieve, and quit WebDriver instances.
 */
public class DriverUtils {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    /**
     * Initializes a new WebDriver instance with ChromeOptions.
     * Configures browser settings such as disabling notifications,
     * password manager, and running in guest mode.
     *
     * @return initialized WebDriver instance
     */
    public static WebDriver initDriver() {
        ChromeOptions options = new ChromeOptions();
        // Open browser in guest mode
        options.addArguments("--guest");
        // Disable notifications, info bars, extensions, and save password prompt
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");

        // Disable Chrome password manager
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        driver.set(new ChromeDriver(options));
        getDriver().manage().window().maximize();
        return getDriver();
    }

    /**
     * Gets the current WebDriver instance for the thread.
     *
     * @return WebDriver instance
     */
    public static WebDriver getDriver() {
        return driver.get();
    }

    /**
     * Quits the current WebDriver instance and removes it from ThreadLocal.
     */
    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }
}