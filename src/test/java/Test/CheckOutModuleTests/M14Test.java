package Test.CheckOutModuleTests;

import Base.BaseTest;
import Constants.Messages;
import Models.User;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class M14Test extends BaseTest {
    @Test
    @Description("User can purchase success while login in checkout process")
    public void verifyUserCanPurchaseProductSuccessAfterLoginFromCheckoutPopup() {

        productDetails = home.openFirstProductAvailable();

        cart = productDetails.addProductToCart();

        cart.checkOutProduct();

        Assert.assertTrue(cart.isLoginMessageDisplayed(), "The login message is not displayed");
        Assert.assertEquals(cart.getLoginMessage(), Messages.LOGIN_MSG, "The login message is incorrect");

        // Login from the checkout popup and verify the user can purchase product successfully
        cart.login().login(User.USER);

        userProfile = cart.menu().openProfile();

        User expectedUserInfor = userProfile.getUserInfor();

        userProfile.backToProductDetail();

        productDetails.openCart();

        checkOut = cart.checkOutProduct();

        checkOut.fillAddressInformation(expectedUserInfor.getAddress());

        checkOut.fillPassword(User.USER.getPassword());

        checkoutSuccess = checkOut.payment();

        Assert.assertTrue(checkoutSuccess.getSuccessMessage().contains(Messages.SUCCES_MSG), "Success message does not contain the expected text");
        Assert.assertTrue(checkoutSuccess.getUserNameInMessage().contains(expectedUserInfor.getName()), "User name in success message does not contain the expected text");
    }
}
