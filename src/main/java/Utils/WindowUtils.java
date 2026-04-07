package Utils;

import org.openqa.selenium.WebDriver;
import java.util.Set;

/**
 * Utility class for handling browser window and tab operations.
 * Provides methods for switching between tabs and managing browser windows.
 */
public class WindowUtils {

    /**
     * Switches to the newly opened tab.
     */
    public static void switchToNewTab() {
        WebDriver driver = DriverUtils.getDriver();
        String currentWindow = driver.getCurrentUrl();
        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {
            if (!window.equals(currentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    /**
     * Switches back to the original tab.
     */
    public static void switchToOriginalTab() {
        WebDriver driver = DriverUtils.getDriver();
        String originalWindow = driver.getWindowHandles().iterator().next();
        driver.switchTo().window(originalWindow);
    }

    /**
     * Closes the current browser tab.
     */
    public static void closeCurrentTab() {
        WebDriver driver = DriverUtils.getDriver();
        driver.close();
    }
}