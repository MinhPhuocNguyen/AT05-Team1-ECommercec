package Test.CheckOutModuleTests;

import Base.BaseTest;
import Constants.Messages;
import Models.User;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class M13Test extends BaseTest {
    @Test
    @Description("User cannot purchase with empty information in checkout process")
    public void verifyUserPurchaseUnsuccessWithEmptyInfor() {
        // Login as a regular user
        home.login(User.USER);

        productDetails = home.openFirstProductAvailable();

        cart = productDetails.addProductToCart();

        checkOut = cart.checkOutProduct();
        checkOut.clearAddressInformation();
        checkOut.payment();

        Assert.assertTrue(checkOut.isAddressAlertMsgDisplayed(), "Address alert message is not displayed);");
        Assert.assertEquals(checkOut.getAddressAlertMsg(), Messages.ADDRESS_MSG, "The address alert message is displayed incorrect");
        Assert.assertTrue(checkOut.isPasswordAlertMsgDisplayed(), "Password alert message is not displayed");
        Assert.assertEquals(checkOut.getPasswordAlertMsg(), Messages.PASSWORD_MSG, "The password alert message is displayed incorrect");
    }
}
