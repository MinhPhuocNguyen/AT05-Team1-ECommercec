package Test.CartModuleTests;

import Base.BaseTest;
import Constants.Messages;
import Models.Product;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class M09Test extends BaseTest {
    @Test
    @Description("User can remove selected product in cart")
    public void verifyUserCanRemoveSelectedProductFromCart() {

        Product target = home.getFirstProductAvailable();

        searchPopup = home.searchProduct(target.getName());

        productDetails = searchPopup.openProduct(target.getName());

        cart = productDetails.addProductToCart();

        cart.removeCartItemByPosition(1);

        Assert.assertTrue(cart.isEmptyCartMessageDisplayed(), "Empty cart message is not displayed");
        Assert.assertEquals(cart.getEmptyCartMessage(), Messages.EMPTY_MSG,"The message content is inaccurate");
    }
}
