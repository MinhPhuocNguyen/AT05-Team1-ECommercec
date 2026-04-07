package Test.CheckOutModuleTests;

import Base.BaseTest;
import Constants.Messages;
import Models.User;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class M15Test extends BaseTest {
    @Test
    @Description("User can check out success after login from beginning")
    public void verifyLoggedInUserPurchaseItemsSuccess() {
        // Login as a regular user
        home.login(User.USER);

        userProfile = home.openProfile();

        User expectedUser = userProfile.getUserInfor();

        userProfile.backToHome();


        cart = home.addFirstProductAvailableToCart();

        checkOut = cart.checkOutProduct();

        checkOut.fillPassword(User.USER.getPassword());

        checkOut.fillAddressInformation(expectedUser.getAddress());

        checkoutSuccess = checkOut.payment();

        Assert.assertTrue(checkoutSuccess.getSuccessMessage().contains(Messages.SUCCES_MSG), "Success message does not contain the expected text");
        Assert.assertTrue(checkoutSuccess.getUserNameInMessage().contains(expectedUser.getName()), "User name in success message does not contain the expected text");
    }
}
