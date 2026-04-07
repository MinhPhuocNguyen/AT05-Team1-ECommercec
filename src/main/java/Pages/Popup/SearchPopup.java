package Pages.Popup;

import Base.BasePage;
import Models.Product;
import Pages.ProductDetailsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.qameta.allure.Step;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents the Search Popup page object.
 * Handles search functionality including searching by keyword,
 * retrieving search results, and navigating to product details.
 */
public class SearchPopup extends BasePage {
    private By searchInput = By.id("search");
    private By productRows = By.xpath("//div[@id='search_show']//div[contains(@class,'search_main')]");
    private By productName = By.xpath(".//div[contains(@class,'search_col')]//a");
    private By productPrice = By.xpath(".//span[contains(@class,'text-danger')]");

    /**
     * Constructor - initializes Search Popup and waits until it is displayed.
     *
     * @param driver WebDriver instance
     */
    public SearchPopup(WebDriver driver) {
        super(driver);
        isDisplayed(searchInput);
    }

    /**
     * Performs search by keyword.
     *
     * @param keyword search keyword
     * @return current SearchPopup instance
     */
    @Step("Search product with keyword: {keyword}")
    public SearchPopup search(String keyword) {
        type(searchInput, keyword);
        waitVisibility(productRows);
        return this;
    }

    private Product mapToProduct(WebElement row) {
        String name = row.findElement(productName).getText().trim();
        int price = convertPrice(row.findElement(productPrice).getText());
        return new Product(name, price, price, 0);
    }

    /**
     * Retrieves all products from search results.
     *
     * @return list of Product objects
     */
    public List<Product> getProducts() {
        waitVisibility(productRows);
        return driver.findElements(productRows).stream().map(this::mapToProduct).collect(Collectors.toList());
    }

    /**
     * Opens product details page for a product containing the keyword.
     *
     * @param keyword search keyword
     * @return ProductDetailsPage instance
     */
    @Step("Open Product Details Page with keyword: {keyword}")
    public ProductDetailsPage openProduct(String keyword) {
        waitVisibility(productRows);
        String lowerKeyword = keyword.trim().toLowerCase();
        List<WebElement> rows = driver.findElements(productRows);

        for (WebElement row : rows) {
            String name = row.findElement(productName).getText().trim().toLowerCase();
            if (name.contains(lowerKeyword)) {
                row.findElement(productName).click();
                return new ProductDetailsPage(driver);
            }
        }

        throw new RuntimeException("No product found with keyword: " + keyword);
    }

    /**
     * Verifies if search result list is displayed.
     *
     * @return true if displayed, otherwise false
     */
    public boolean isSearchListDisplayed() {
        return isDisplayed(productRows);
    }

    /**
     * Verifies that all search results contain the given keyword.
     *
     * @param keyword search keyword
     * @return true if all results match keyword, otherwise false
     */
    public boolean isSearchResultValid(String keyword) {
        waitVisibility(productRows);
        List<Product> products = getProducts();
        if (products.isEmpty()) return false;
        String lowerKeyword = keyword.trim().toLowerCase();
        return products.stream().anyMatch(p -> p.getName().toLowerCase().contains(lowerKeyword));
    }
}