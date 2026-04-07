package Pages;

import Models.Product;
import Base.BasePage;
import Pages.Popup.CartPopup;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

/**
 * Represents the Product Details Page.
 * Provides actions and verifications related to a specific product,
 * including retrieving product information and adding product to cart.
 */
public class ProductDetailsPage extends BasePage {
    private By addToCartBtn = By.xpath("//button[@class='btn btn-danger btn-block name-big cart_class' and text()='Thêm vào giỏ hàng']");
    private By productName = By.xpath("//div[@class='name']//span[@class='text-primary font-150']");
    private By priceAfterDiscount = By.xpath("//div[@class='price-new']");
    private By priceBeforeDiscount = By.xpath("//div[@class='price-old']");
    private By discount = By.xpath("//div[@class='promotion ']//p[1]");
    private By productDesciption = By.id("home");
    private By commentSection = By.id("messages");

    /**
     * Constructor - initializes Product Details Page and waits until it is loaded.
     *
     * @param driver WebDriver instance
     */
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
        isDisplayed(addToCartBtn);
    }

    /**
     * Verifies if "Add to Cart" button is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isAddToCartButtonDisplayed() {
        return isDisplayed(addToCartBtn);
    }

    public boolean isProductDesciptionDisplayed() {
        return isDisplayed(productDesciption);
    }

    public boolean isCommentSectionDisplayed() {
        return isDisplayed(commentSection);
    }

    public boolean isProductPriceDisplayed() {
        return isDisplayed(priceBeforeDiscount);
    }

    /**
     * Adds current product to cart.
     *
     * @return CartPopup instance
     */
    @Step("Add product to Cart from Product Details Page")
    public CartPopup addProductToCart() {
        click(addToCartBtn);
        return new CartPopup(driver);
    }

    /**
     * Gets product information including name, price before discount,
     * price after discount, and discount rate.
     *
     * @return Product object
     */
    public Product getProductInfor() {
        String name = getText(productName).trim();

        String priceText = driver.findElement(priceBeforeDiscount).getText();
        int originalPrice = convertPrice(priceText);

        String priceAftDiscountText = driver.findElement(priceAfterDiscount).getText();
        int discountPrice = convertPrice(priceAftDiscountText);

        int discountRate = 0;
        if (isDisplayed(discount)) {
            String discountText = driver.findElement(discount).getText();
            discountRate = convertDiscount(discountText);
        }
        return new Product(name, originalPrice, discountPrice, discountRate);
    }

    /**
     * Opens cart popup from product details page.
     *
     * @return CartPopup instance
     */
    @Step("Open Cart Popup from Product Details Page")
    public CartPopup openCart() {
        menu().clickCartBtn();
        return new CartPopup(driver);
    }
}