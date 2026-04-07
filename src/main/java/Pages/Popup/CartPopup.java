package Pages.Popup;

import Base.BasePage;
import Models.CartItems;
import Models.Product;
import Pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import io.qameta.allure.Step;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents the Cart Popup page object.
 * Provides actions and verifications related to cart functionality such as
 * retrieving product information, updating quantity, removing items,
 * and proceeding to checkout.
 */
public class CartPopup extends BasePage {
    private By cartHeader = By.xpath("//div[contains(@id,'cart_modal')]//h4");
    private By itemsList = By.xpath("//div[@id='view_cart']//tbody/tr[not(.//label[contains(@class,'toal_money')])]");
    private By totalMoney = By.xpath("//label[contains(@class,'pull-right') and contains(@class,'toal_money')]");
    private By checkOutBtn = By.id("order_product");
    private By emptyCartMessage = By.xpath("//div[contains(@id,'view_cart')]//h1");
    private By loginMessage = By.xpath("//div[@id='error_cart']//p");
    private By loginBtn = By.xpath("//div[@id='error_cart']//a[text()='Click vào đây để đăng nhập']");
    private By closeCartBtn = By.xpath("//div[@id='cart_modal']//button[contains(@class,'close') and contains (@class,'modal-close')]");
    private String cellXpath =
            ".//td[count(ancestor::table//thead//td[label[normalize-space(.)='%s']]/preceding-sibling::td) + 1]";

    /**
     * Constructor - initializes CartPopup and waits until it is displayed.
     *
     * @param driver WebDriver instance
     */
    public CartPopup(WebDriver driver) {
        super(driver);
        isDisplayed(checkOutBtn);
    }

    /**
     * Calculate discount price from original price and discount rate
     */
    private int calculateDiscountPrice(int originalPrice, int discountRate) {
        return originalPrice * (100 - discountRate) / 100;
    }

    /**
     * Retrieves the text value of a cell within a given table row based on the specified column name.
     *
     * <p>This method dynamically determines the column index by locating a header cell in the table's
     * <thead> section. The header cell is identified as a <td> element containing a <label> whose
     * normalized text matches the provided {@code columnName}. The index is calculated by counting
     * the number of preceding sibling <td> elements of the matched header cell.
     *
     * <p>Using this calculated index, the corresponding <td> element is located within the provided
     * {@code row}, and its text content is retrieved and trimmed.
     *
     * @param row the {@link WebElement} representing the table row (<tr>) containing the target cell
     * @param columnName the visible text of the column header used to identify the desired cell
     * @return the trimmed text content of the corresponding cell in the specified row
     * @throws org.openqa.selenium.NoSuchElementException if the header or corresponding cell cannot be found
     */
    private String getCellData(WebElement row, String columnName) {
        String dynamicXpath = String.format(
                ".//td[count(ancestor::table//thead//td[label[normalize-space(.)='%s']]/preceding-sibling::td) + 1]",
                columnName
        );
        return row.findElement(By.xpath(dynamicXpath)).getText().trim();
    }

    /**
     * Map UI row to CartItems model (EXPECTED DATA)
     */
    private CartItems mapRowToCartItem(WebElement row) {

        String name = getCellData(row, "Tên sản phẩm");

        int discountRate = convertDiscount(
                getCellData(row, "Giảm giá")
        );

        WebElement quantityDropdown = row.findElement(By.xpath(
                ".//td[count(ancestor::table//thead//td[label[normalize-space(.)='Số lượng']]/preceding-sibling::td) + 1]//select"
        ));
        int quantity = Integer.parseInt(
                new Select(quantityDropdown).getFirstSelectedOption().getAttribute("value")
        );

        int originalPrice = convertPrice(
                getCellData(row, "Đơn giá")
        );

        int discountPrice = calculateDiscountPrice(originalPrice, discountRate);

        Product product = new Product(name, originalPrice, discountPrice, discountRate);

        return new CartItems(product, quantity);
    }

    /**
     * Get ACTUAL item total from UI row
     */
    private int getItemTotalFromRow(WebElement row) {
        return Integer.parseInt(row.findElement(By.xpath(".//td[6]")).getText().replaceAll("[^0-9]",""));
    }

    /**
     * Get item total by position (ACTUAL)
     */
    @Step("Get item total at position {position}")
    public int getItemTotalByPosition(int position) {
        int realPosition = position - 1;
        WebElement row = driver.findElements(itemsList).get(realPosition);
        return getItemTotalFromRow(row);
    }

    /**
     * Verifies if cart popup is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isCartPopupDisplayed() {
        return isDisplayed(cartHeader);
    }

    /**
     * Verifies if items list is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isItemsListDisplayed() {
        return isDisplayed(itemsList);
    }

    /**
     * Counts number of items in cart.
     *
     * @return number of cart items
     */
    public int countCartItems() {
        return driver.findElements(itemsList).size();
    }

    /**
     * Increases product quantity by selecting value from dropdown.
     *
     * @param position row index (1-based)
     * @param value value to select
     * @return current CartPopup instance
     */
    @Step("Change product quantity at {position} to {value}")
    public CartPopup changeQuantityItemAtPosition(int position, int value) {

        int realPosition = position - 1;

        WebElement oldRow = driver.findElements(itemsList).get(realPosition);

        int oldTotal = getItemTotalFromRow(oldRow);

        Select select = new Select(oldRow.findElement(By.xpath(".//select")));
        select.selectByValue(String.valueOf(value));

        wait.until(driver1 -> {
            WebElement newRow = driver.findElements(itemsList).get(realPosition);
            int newTotal = getItemTotalFromRow(newRow);
            return newTotal != oldTotal;
        });
        return this;
    }

    /**
     * Removes item from cart by row index.
     *
     * @param position row index (1-based)
     * @return current CartPopup instance
     */
    @Step("Remove product at {position} from Cart")
    public CartPopup removeCartItemByPosition(int position) {
        int realPosition = position - 1;
        WebElement row = driver.findElements(itemsList).get(realPosition);
        row.findElement(By.xpath(".//span[contains(@class,'delete_cart')]")).click();
        wait.until(ExpectedConditions.stalenessOf(row));
        return this;
    }

    /**
     * Gets total money of the cart.
     *
     * @return total amount as integer
     */
    public int getTotalMoney() {
        String totalMoneyText = getText(totalMoney);
        return Integer.parseInt(totalMoneyText.replaceAll("[^0-9]", ""));
    }

    /**
     * Gets CartProduct object by index.
     *
     * @param position row index (1-based)
     * @return CartProduct object
     */
    public CartItems getCartItemByPosition(int position) {
        if (position <= 0) {
            throw new RuntimeException("Position must be greater than 0: " + position);
        }
        List<CartItems> items = getCartItems();
        int realPosition = position - 1;
        if (realPosition >= items.size()) {
            throw new RuntimeException("Position out of range: " + position);
        }
        return items.get(realPosition);
    }

    /**
     * Gets all products in cart.
     *
     * @return list of CartProduct
     */
    public List<CartItems> getCartItems() {
        return driver.findElements(itemsList).stream().map(this::mapRowToCartItem).collect(Collectors.toList());
    }

    /**
     * Closes cart popup.
     *
     * @return HomePage instance
     */
    @Step("Close Cart and back to HomePage")
    public HomePage closeCart() {
        click(closeCartBtn);
        return new HomePage(driver);
    }

    /**
     * Checks if empty cart message is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isEmptyCartMessageDisplayed() {
        return isDisplayed(emptyCartMessage);
    }

    /**
     * Gets empty cart message text.
     *
     * @return empty cart message
     */
    public String getEmptyCartMessage() {
        return getText(emptyCartMessage);
    }

    /**
     * Clicks checkout button.
     *
     * @return CheckOutPopup instance
     */
    @Step("Click Check Out button to payment process")
    public CheckOutPopup checkOutProduct() {
        click(checkOutBtn);
        return new CheckOutPopup(driver);
    }

    /**
     * Verifies if login message is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isLoginMessageDisplayed() {
        return isDisplayed(loginMessage);
    }

    /**
     * Gets cleaned login message text.
     *
     * @return login message without extra characters
     */
    public String getLoginMessage() {
        return getText(loginMessage).replaceAll("×","").replaceAll("Click vào đây để đăng nhập","").replaceAll("\\s+", " ").trim();
    }

    /**
     * Clicks login button from cart popup.
     *
     * @return LoginPopup instance
     */
    @Step("Click login button from Cart")
    public LoginPopup login() {
        click(loginBtn);
        return new LoginPopup(driver);
    }
}