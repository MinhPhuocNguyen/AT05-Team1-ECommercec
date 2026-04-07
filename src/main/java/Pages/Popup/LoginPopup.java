package Pages.Popup;

import Base.BasePage;
import Models.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.qameta.allure.Step;

/**
 * Represents the Login Popup page object.
 * Handles user authentication actions within the login modal.
 */
public class LoginPopup extends BasePage {
    private By usernameField = By.id("e_p_lg");
    private By passwordField = By.id("pass_lg");
    private By loginBtn = By.xpath(".//input[@id='submit_lg']");
    private By loginPopup = By.xpath("//div[@id='login']//div[@class='modal-content']");

    /**
     * Constructor - initializes Login Popup and waits until it is displayed.
     *
     * @param driver WebDriver instance
     */
    public LoginPopup(WebDriver driver) {
        super(driver);
        isDisplayed(usernameField);
    }

    /**
     * Performs login using provided user credentials.
     * If the popup still exists after clicking login, retries clicking.
     * Waits until the login popup disappears.
     *
     * @param user User object containing username and password
     */
    @Step("Login with user: {user.username}")
    public void login(User user) {
        type(usernameField, user.getUsername());
        type(passwordField, user.getPassword());

        wait.until(ExpectedConditions.attributeToBe(passwordField, "value", user.getPassword()));

        click(loginBtn);
        //Click again if popup still exist
        if (isDisplayed(loginPopup)) {
            click(loginBtn);
        }
        //Wait Popup close
        waitInvisibility(loginPopup);
    }
}