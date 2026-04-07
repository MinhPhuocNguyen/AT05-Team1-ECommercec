package Pages;

import Base.BasePage;
import Models.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

/**
 * Represents the User Profile Page.
 * Provides methods to retrieve user information and navigate back to other pages.
 */
public class UserProfilePage extends BasePage {
    private By name = By.name("name");
    private By email = By.name("email");
    private By phone = By.name("phone");
    private By address = By.name("address");
    private By password = By.name("password");
    private By homeIndicator = By.id("home-sildeshow");
    private By productDetailIndicator = By.xpath("//div[@class='carousel-inner']");

    /**
     * Constructor - initializes User Profile Page.
     *
     * @param driver WebDriver instance
     */
    public UserProfilePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Gets user information from profile page.
     *
     * @return User object containing name, email, phone, and address
     */
    public User getUserInfor() {
        return new User(
                getTextContent(name),
                getTextContent(email),
                getTextContent(phone),
                getTextContent(address)
        );
    }

    /**
     * Navigates back to Home Page.
     *
     * @return HomePage instance
     */
    @Step("Back to Home Page from User Profile Page")
    public HomePage backToHome() {
        goBack(homeIndicator);
        return new HomePage(driver);
    }

    /**
     * Navigates back to Product Details Page.
     *
     * @return ProductDetailsPage instance
     */
    @Step("Back to Product Details Page from User Profile Page")
    public ProductDetailsPage backToProductDetail() {
        goBack(productDetailIndicator);
        return new ProductDetailsPage(driver);
    }
}