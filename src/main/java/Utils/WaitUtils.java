package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Utility class for handling explicit waits in Selenium.
 * Provides reusable methods for waiting on common conditions such as visibility,
 * invisibility, and number of browser windows.
 */
public class WaitUtils {

    private static final int TimeOUT_SECONDS = 10;

    /**
     * Waits until the element located by the given locator is visible.
     *
     * @param locator By locator of the element
     */
    public static void waitForElementToBeVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(DriverUtils.getDriver(), Duration.ofSeconds(TimeOUT_SECONDS));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits until the element located by the given locator is invisible.
     *
     * @param locator By locator of the element
     */
    public static void waitForElementToBeInvisible(By locator) {
        WebDriverWait wait = new WebDriverWait(DriverUtils.getDriver(), Duration.ofSeconds(TimeOUT_SECONDS));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Waits until the number of browser windows equals the expected number.
     *
     * @param expectedNumder expected number of windows
     */
    public static void waitForNumberOfWindows(int expectedNumder) {
        WebDriverWait wait = new WebDriverWait(DriverUtils.getDriver(), Duration.ofSeconds(TimeOUT_SECONDS));
        wait.until(ExpectedConditions.numberOfWindowsToBe(expectedNumder));
    }
}