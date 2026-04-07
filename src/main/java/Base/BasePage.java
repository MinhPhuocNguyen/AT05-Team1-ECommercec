package Base;

import Pages.Components.MenuBar;
import Utils.DriverUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * BasePage serves as a parent class for all page objects in the application.
 * It provides common Selenium WebDriver operations such as click, type,
 * getText, wait conditions, and basic conversions.
 * It also includes access to common components like the MenuBar.
 */
public class BasePage {

    /** The WebDriver instance used for interacting with the web page */
    protected WebDriver driver;

    /** WebDriverWait instance for explicit waits */
    protected WebDriverWait wait;

    /**
     * Constructor initializes the BasePage with a WebDriver instance
     * and sets up a WebDriverWait with a default timeout of 10 seconds.
     *
     * @param driver the WebDriver instance to interact with the browser
     */
    public BasePage(WebDriver driver) {
        this.driver = DriverUtils.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Returns the MenuBar component associated with the page.
     *
     * @return a MenuBar instance
     */
    public MenuBar menu() {
        return new MenuBar(driver);
    }

    /**
     * Clicks on the web element located by the given locator after waiting
     * for it to be clickable.
     *
     * @param locator the locator used to find the element
     */
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).click();
    }

    /**
     * Types the specified text into the web element located by the given locator
     * after waiting for it to be visible.
     *
     * @param locator the locator used to find the element
     * @param text the text to type into the element
     */
    protected void type(By locator, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).sendKeys(text);
    }

    /**
     * Retrieves the visible text of the web element located by the given locator.
     *
     * @param locator the locator used to find the element
     * @return the visible text of the element
     */
    protected String getText(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElement(locator).getText();
    }

    /**
     * Checks if the web element located by the given locator is displayed on the page.
     *
     * @param locator the locator used to find the element
     * @return true if the element is displayed, false otherwise
     */
    protected boolean isDisplayed(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
    }

    /**
     * Checks if the web element located by the given locator is enabled.
     *
     * @param locator the locator used to find the element
     * @return true if the element is enabled, false otherwise
     */
    protected boolean isEnabled(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isEnabled();
    }

    /**
     * Clears the text of the web element located by the given locator.
     *
     * @param locator the locator used to find the element
     */
    protected void clear(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).clear();
    }

    /**
     * Retrieves the value attribute (text content) of the web element
     * located by the given locator.
     *
     * @param locator the locator used to find the element
     * @return the value attribute of the element
     */
    protected String getTextContent(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElement(locator).getAttribute("value");
    }

    /**
     * Waits for the web element located by the given locator to become invisible.
     *
     * @param locator the locator used to find the element
     */
    protected void waitInvisibility(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Waits for the web element located by the given locator to become visible.
     *
     * @param locator the locator used to find the element
     */
    protected void waitVisibility(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Navigates back to the previous page and waits for the element
     * located by the given locator to be visible.
     *
     * @param locator the locator used to ensure the previous page is loaded
     */
    protected void goBack(By locator) {
        driver.navigate().back();
        waitVisibility(locator);
    }

    /**
     * Converts a string containing a price (with non-numeric characters)
     * into an integer.
     *
     * @param text the text containing the price
     * @return the numeric value of the price
     */
    protected int convertPrice(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    /**
     * Converts a string containing a discount (with non-numeric characters)
     * into an integer.
     *
     * @param text the text containing the discount
     * @return the numeric value of the discount
     */
    protected int convertDiscount(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}