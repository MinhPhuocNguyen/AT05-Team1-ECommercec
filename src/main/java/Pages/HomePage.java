package Pages;

import Base.BasePage;
import Models.Product;
import Models.User;
import Pages.Popup.CartPopup;
import Pages.Popup.SearchPopup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.qameta.allure.Step;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents the Home Page of the application.
 * Provides actions related to products, navigation, and user interactions
 * such as login, search, and cart operations.
 */
public class HomePage extends BasePage {

    /** Locator for product list on homepage */
    private By productsList = By.xpath("//div[@class='col-md-8']//div[@class='col-xs-6 col-sm-4 col-md-3']");

    /**
     * Constructor - initializes HomePage.
     *
     * @param driver WebDriver instance
     */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Maps a product WebElement to a Product object.
     * Also validates product availability based on "Add to Cart" button state.
     *
     * @param item WebElement representing a product
     * @return Product object if available, otherwise null
     */
    private Product mapToProduct(WebElement item) {
        String name = item.findElement(By.xpath(".//div[@class='products-content-label']//a"))
                .getText().trim();

        String priceText = item.findElement(By.xpath(".//p[@class='text-danger']")).getText();
        if (priceText.isEmpty()) {
            return null;
        }
        int displayedPrice = convertPrice(priceText);

        // Check availability
        List<WebElement> buttons = item.findElements(By.xpath(".//button[.//span[text()='Thêm vào giỏ']]"));

        boolean isAvailable = !buttons.isEmpty() && buttons.get(0).isDisplayed() && buttons.get(0).isEnabled() && !buttons.get(0).getAttribute("class").contains("disabled");

        if (!isAvailable) {
            return null;
        }

        return new Product(name, displayedPrice, displayedPrice, 0);
    }

    /**
     * Gets list of available product WebElements.
     *
     * @return list of WebElement representing available products
     */
    private List<WebElement> getAvailableProductElements() {
        waitVisibility(productsList);
        return driver.findElements(productsList).stream().filter(item -> mapToProduct(item) != null).collect(Collectors.toList());
    }

    /**
     * Gets available product WebElement by position (1-based index).
     *
     * @param position position of product (1-based)
     * @return WebElement or null if not found
     */
    private WebElement getAvailableProductElementByPosition(int position) {

        int realPosition = position - 1;

        List<WebElement> products = getAvailableProductElements();

        if (products.size() <= realPosition) {
            return null;
        }

        return products.get(realPosition);
    }

    /**
     * Gets the first available product.
     *
     * @return Product object or null if none available
     */
    @Step("Get first available product")
    public Product getFirstProductAvailable() {
        WebElement element = getAvailableProductElementByPosition(1);
        //Avoid NullPointerException
        if (element == null) {
            return null;
        }
        return mapToProduct(element);
    }

    /**
     * Gets the second available product.
     *
     * @return Product object or null if none available
     */
    @Step("Get second available product")
    public Product getSecondProductAvailable() {
        WebElement element = getAvailableProductElementByPosition(2);
        //Avoid NullPointerException
        if (element == null) {
            return null;
        }
        return mapToProduct(element);
    }

    /**
     * Opens product details page of the first available product.
     *
     * @return ProductDetailsPage instance
     */
    @Step("Open first available product")
    public ProductDetailsPage openFirstProductAvailable() {
        WebElement element = getAvailableProductElementByPosition(1);

        if (element == null) {
            return null;
        }

        element.findElement(By.xpath(".//a")).click();
        return new ProductDetailsPage(driver);
    }

    /**
     * Opens product details page of the second available product.
     *
     * @return ProductDetailsPage instance
     */
    @Step("Open second available product")
    public ProductDetailsPage openSecondProductAvailable() {

        WebElement element = getAvailableProductElementByPosition(2);

        if (element == null) {
            return null;
        }

        element.findElement(By.xpath(".//a")).click();
        return new ProductDetailsPage(driver);
    }

    /**
     * Adds the first available product to cart.
     *
     * @return CartPopup instance
     */
    @Step("Add first available product into Cart")
    public CartPopup addFirstProductAvailableToCart() {
        WebElement element = getAvailableProductElementByPosition(1);

        if (element == null) {
            return null;
        }

        element.findElement(By.xpath(".//button//span[text()='Thêm vào giỏ']")).click();
        return new CartPopup(driver);
    }

    /**
     * Adds the second available product to cart.
     *
     * @return CartPopup instance
     */
    @Step("Add second available product into Cart")
    public CartPopup addSecondProductAvailableToCart() {

        WebElement element = getAvailableProductElementByPosition(2);

        if (element == null) {
            return null;
        }

        element.findElement(By.xpath(".//button//span[text()='Thêm vào giỏ']")).click();
        return new CartPopup(driver);
    }

    /**
     * Searches product by keyword.
     *
     * @param keyword search keyword
     * @return SearchPopup instance
     */
    @Step("Search product with: {keyword} from HomePage")
    public SearchPopup searchProduct(String keyword) {
        return menu().clickSearchBar().search(keyword);
    }

    /**
     * Performs login from homepage.
     *
     * @param user User object containing credentials
     * @return current HomePage instance
     */
    @Step("Login from HomePage with user: {user.username}")
    public HomePage login(User user) {
        menu().clickLoginBtn().login(user);
        return this;
    }

    /**
     * Opens cart popup.
     *
     * @return CartPopup instance
     */
    @Step("Open Cart from HomePage")
    public CartPopup openCart() {
        menu().clickCartBtn();
        return new CartPopup(driver);
    }

    /**
     * Opens user profile page.
     *
     * @return UserProfilePage instance
     */
    @Step("Open User Profile Page from Homepage")
    public UserProfilePage openProfile() {
        menu().openProfile();
        return new UserProfilePage(driver);
    }

    /**
     * Verifies if search bar is usable.
     *
     * @return true if usable, otherwise false
     */
    public boolean isSearchBarUsable() {
        return menu().isSeachBarUsable();
    }
}
