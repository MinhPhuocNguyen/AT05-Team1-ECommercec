package Pages.Popup;

import Models.Product;
import Base.BasePage;
import Models.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents the Checkout Popup page object.
 * Handles actions and verifications related to checkout such as
 * retrieving product details, user information, and completing payment.
 */
public class CheckOutPopup extends BasePage {
    private By checkOutHeader = By.xpath("//div[contains(@id,'order_modal')]//h4");
    private By listItems = By.xpath("//div[@id='list_order']//div[@class='row information-list']");
    private By totalAmount = By.xpath("//div[@id='list_order']//div[@class='col-md-12 text-center']//span[@class=' text-danger ']");
    private By userInfor = By.id("user_order");
    private By userName = By.id("name_od");
    private By email = By.id("email_od");
    private By phoneNumber = By.id("phone_od");
    private By addressInfor = By.id("address_od");
    private By passwordField = By.id("password_od");
    private By paymenBtn = By.xpath(".//button[@id='order_success']");
    private By addressAlertMsg = By.id("address_e_od");
    private By passwordAlertMsg = By.id("password_e_od");

    /**
     * Constructor - initializes Checkout Popup.
     *
     * @param driver WebDriver instance
     */
    public CheckOutPopup(WebDriver driver) {
        super(driver);
    }

    /**
     * Verifies if checkout popup is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isCheckOutPopupDisplayed() {
        return isDisplayed(checkOutHeader);
    }

    /**
     * Gets all product rows in checkout.
     *
     * @return list of WebElement rows
     */
    private List<WebElement> getRows() {
        return driver.findElements(listItems);
    }

    /**
     * Gets total number of items in checkout.
     *
     * @return item count
     */
    public int getItemCount() {
        return getRows().size();
    }

    /**
     * Maps a row element to a Product object.
     *
     * @param row WebElement row
     * @return Product object
     */
    private Product mapRowToProduct(WebElement row) {
        String name = row.findElement(By.xpath(".//label")).getText().trim();
        int disconutRate = convertDiscount(row.findElement(By.xpath(".//span[contains(text(),'%')]")).getText());
        int originalPrice = convertPrice(row.findElement(By.xpath(".//span[contains(text(),'đ')]")).getText());
        int discountPrice = originalPrice * (100 - disconutRate) / 100;
        return new Product(name, originalPrice, discountPrice, disconutRate);
    }

    /**
     * Retrieves all products in checkout.
     *
     * @return list of Product objects
     */
    public List<Product> getProducts() {
        waitVisibility(listItems);
        return getRows().stream().map(this::mapRowToProduct).collect(Collectors.toList());
    }

    /**
     * Retrieves product by position in checkout list.
     *
     * @param position 1-based index
     * @return Product object
     */
    public Product getProductByPosition(int position) {
        if (position <= 0) {
            throw new RuntimeException("Position must be greater than 0: " + position);
        }
        List<Product> products = getProducts();
        int realPosition = position - 1;
        if (realPosition >= products.size()) {
            throw new RuntimeException("Position out of range: " + position);
        }
        return products.get(realPosition);
    }

    /**
     * Gets total checkout amount.
     *
     * @return total amount as integer
     */
    public int getTotal() {
        String totalMoneyText = getText(totalAmount);
        return Integer.parseInt(totalMoneyText.replaceAll("[^0-9]", ""));
    }

    /**
     * Verifies if user information section is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isUserInformationDisplayed() {
        return isDisplayed(userInfor);
    }

    /**
     * Gets user name.
     *
     * @return user name
     */
    public String getUserName() {
        return getTextContent(userName);
    }

    /**
     * Gets user email.
     *
     * @return email
     */
    public String getEmail() {
        return getTextContent(email);
    }

    /**
     * Gets user phone number.
     *
     * @return phone number
     */
    public String getPhoneNumber() {
        return getTextContent(phoneNumber);
    }

    /**
     * Gets user address.
     *
     * @return address
     */
    public String getAddress() {
        return getTextContent(addressInfor);
    }

    /**
     * Gets password value.
     *
     * @return password
     */
    public String getPassword() {
        return getTextContent(passwordField);
    }

    /**
     * Clears address input field.
     */
    @Step("Clear address information in checkout")
    public void clearAddressInformation() {
        clear(addressInfor);
    }

    /**
     * Fills address information if empty.
     *
     * @param address address value
     */
    @Step("Enter address: {address} if there is no data")
    public void fillAddressInformation(String address) {
        if (getAddress().isEmpty()) {
            type(addressInfor, address);
        }
    }

    /**
     * Fills password if empty.
     *
     * @param password password value
     */
    @Step("Enter password: {password} if there is no data ")
    public void fillPassword(String password) {
        if (getPassword().isEmpty()) {
            type(passwordField, password);
        }
    }

    /**
     * Performs payment action.
     * If popup is still displayed after first click, retries clicking.
     *
     * @return CheckoutSuccessPopup instance
     */
    @Step("Process payment")
    public CheckoutSuccessPopup payment() {

        click(paymenBtn);

        if (isDisplayed(checkOutHeader)) {
            click(paymenBtn);
        }

        return new CheckoutSuccessPopup(driver);
    }

    /**
     * Verifies if address alert message is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isAddressAlertMsgDisplayed() {
        return isDisplayed(addressAlertMsg);
    }

    /**
     * Gets address alert message.
     *
     * @return alert message text
     */
    public String getAddressAlertMsg() {
        return getText(addressAlertMsg);
    }

    /**
     * Verifies if password alert message is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isPasswordAlertMsgDisplayed() {
        return isDisplayed(passwordAlertMsg);
    }

    /**
     * Gets password alert message.
     *
     * @return alert message text
     */
    public String getPasswordAlertMsg() {
        return getText(passwordAlertMsg);
    }
}