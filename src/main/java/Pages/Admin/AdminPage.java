package Pages.Admin;

import Base.BasePage;
import org.openqa.selenium.WebDriver;

/**
 * Represents the Admin page in the application.
 * Provides methods to verify the admin panel and retrieve the current page URL.
 */
public class AdminPage extends BasePage {

    /**
     * Constructs an AdminPage with the specified WebDriver.
     *
     * @param driver the WebDriver instance to interact with the browser
     */
    public AdminPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Checks whether the admin panel is currently displayed
     * by verifying if the URL contains "/admin".
     *
     * @return true if the admin panel is displayed, false otherwise
     */
    public boolean isAdminPanelDisplayed() {
        return driver.getCurrentUrl().contains("/admin");
    }

    /**
     * Returns the current URL of the page.
     * <p>
     * Note: The TODO comment suggests moving URL handling to a separate class for better management.
     *
     * @return the current page URL
     */
    public String isCorrectPage() {
        return driver.getCurrentUrl();
    }
}