package Pages.Popup;

import Base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Represents the Checkout Success Popup page object.
 * Provides methods to retrieve success message information after a successful checkout.
 */
public class CheckoutSuccessPopup extends BasePage {
    private By successHeader = By.xpath("//div[@id='success_modal']//h1");
    private By successMessage = By.xpath("//*[starts-with(text(),'Cảm cơn bạn')]");
    private By userNameInMessage = By.xpath("//*[starts-with(text(),'Vy Van Viet')]");

    /**
     * Constructor - initializes Checkout Success Popup.
     *
     * @param driver WebDriver instance
     */
    public CheckoutSuccessPopup(WebDriver driver) {
        super(driver);
    }

    /**
     * Gets the success message displayed after checkout.
     *
     * @return success message text
     */
    public String getSuccessMessage() {
        return getText(successMessage);
    }

    /**
     * Gets the user name displayed within the success message.
     *
     * @return user name text
     */
    public String getUserNameInMessage() {
        return getText(userNameInMessage);
    }
}