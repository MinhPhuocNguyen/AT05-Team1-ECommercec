package Pages.Components;

import Base.BasePage;
import Pages.Admin.AdminPage;
import Pages.Popup.CartPopup;
import Pages.Popup.LoginPopup;
import Pages.Popup.SearchPopup;
import Pages.UserProfilePage;
import Utils.WaitUtils;
import Utils.WindowUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.qameta.allure.Step;

import java.util.List;

/**
 * Represents the top menu bar component of the application.
 * Provides access to login, search, cart, user profile, and admin control panel functionalities.
 * <p>
 * This class contains methods to interact with top menu elements such as login button, search bar,
 * cart icon, and user dropdown menu.
 */
public class MenuBar extends BasePage {

    private By loginBtn = By.xpath("//div[@class='top-header']//span[text()=' Đăng Nhập']");
    private By searchBar = By.xpath("//div[@class='top-header']//input[@data-toggle='modal']");
    private By usernameDisplay = By.xpath("//div[@class='top-header']//button[@data-hover='dropdown']/span[@class='header-login']");
    private By userDropdowMenu = By.xpath("//div[@class='top-header']//button[@data-hover='dropdown']");
    private By numsOfItemsInCart = By.xpath("//div[@class='top-header']//span[@class='total_product text-danger']");
    private By cartBtn = By.xpath("//div[@class='top-header']//button[@class='btn btn-default cart_modal']");

    /**
     * Constructs a MenuBar component with the specified WebDriver.
     *
     * @param driver the WebDriver instance to interact with the browser
     */
    public MenuBar(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicks the login button to open the Login popup.
     *
     * @return a LoginPopup instance
     */
    @Step("Click Login button to open Login popup")
    public LoginPopup clickLoginBtn() {
        click(loginBtn);
        return new LoginPopup(driver);
    }

    /**
     * Clicks the search bar to open the Search popup.
     *
     * @return a SearchPopup instance
     */
    @Step("Click Search bar to open Search popup")
    public SearchPopup clickSearchBar() {
        click(searchBar);
        return new SearchPopup(driver);
    }

    /**
     * Checks if the search bar is visible and enabled.
     *
     * @return true if the search bar is usable, false otherwise
     */
    public boolean isSeachBarUsable() {
        return isDisplayed(searchBar) && isEnabled(searchBar);
    }

    /**
     * Clicks the cart button to open the Cart popup.
     *
     * @return a CartPopup instance
     */
    @Step("Click Cart button to open Cart")
    public CartPopup clickCartBtn() {
        click(cartBtn);
        return new CartPopup(driver);
    }

    /**
     * Returns the username displayed in the top header.
     *
     * @return the username text
     */
    public String getUsername() {
        return getText(usernameDisplay);
    }

    /**
     * Returns the number of items currently displayed in the cart icon.
     *
     * @return the number of items in the cart
     */
    public int getItemCountInCart() {
        waitVisibility(numsOfItemsInCart);
        List<WebElement> elements = driver.findElements(numsOfItemsInCart);
        String text = elements.get(0).getText().replaceAll("[^0-9]", "");
        if (text.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(text);
    }

    /**
     * Returns the locator for a profile context menu option.
     *
     * @param option the menu option text
     * @return the By locator for the option
     */
    protected By getProfileContextMenuOption(String option) {
        return By.xpath(String.format("//div[@class='top-header']//a[text()='%s']", option));
    }

    /**
     * Opens the Admin Control Panel via the user dropdown menu.
     * Waits for a new window and switches to the new tab.
     *
     * @return an AdminPage instance
     */
    @Step("Open Admin Control Panel from User Menu")
    public AdminPage openAdminControlPanel() {
        click(userDropdowMenu);
        driver.findElement(getProfileContextMenuOption("Admin Control Panel")).click();
        WaitUtils.waitForNumberOfWindows(2);
        WindowUtils.switchToNewTab();
        return new AdminPage(driver);
    }

    /**
     * Opens the User Profile page via the user dropdown menu.
     *
     * @return a UserProfilePage instance
     */
    @Step("Open User Profile Page from User Menu")
    public UserProfilePage openProfile() {
        click(userDropdowMenu);
        driver.findElement(getProfileContextMenuOption("Thông tin cá nhân")).click();
        return new UserProfilePage(driver);
    }
}