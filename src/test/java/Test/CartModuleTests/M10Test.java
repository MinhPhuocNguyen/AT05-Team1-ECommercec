package Test.CartModuleTests;

import Base.BaseTest;
import Models.CartItems;
import Models.Product;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class M10Test extends BaseTest {
    @Test
    @Description("User can remove one selected product in cart")
    public void verifyUserCanRemoveSelectedProductFromCart() {

        Product target1 = home.getFirstProductAvailable();

        cart = home.addFirstProductAvailableToCart();
        cart.closeCart();

        Product target2 = home.getSecondProductAvailable();

        cart = home.addSecondProductAvailableToCart();

        CartItems actual1 = cart.getCartItemByPosition(1);
        CartItems actual2 = cart.getCartItemByPosition(2);

        softAssert.assertEquals(actual1.getProduct().getName(), target1.getName(),"The product name is incorrect");
        softAssert.assertEquals(actual2.getProduct().getName(), target2.getName(), "The product name is incorrect");
        softAssert.assertEquals(actual1.getProduct().getOriginalPrice(), target1.getOriginalPrice(), "The product price is incorrect");
        softAssert.assertEquals(actual2.getProduct().getOriginalPrice(), target2.getOriginalPrice(),"The product price is incorrect");
        softAssert.assertEquals(cart.countCartItems(),2,"The number of items in cart is incorrect");

        cart.removeCartItemByPosition(1);
        CartItems actual3 = cart.getCartItemByPosition(1);

        softAssert.assertEquals(cart.countCartItems(), 1, "The number of items in cart is not correct");
        softAssert.assertEquals(actual3.getProduct().getName(), actual2.getProduct().getName(),"The product name is incorrect");
        softAssert.assertEquals(actual3.getProduct().getOriginalPrice(), actual2.getProduct().getOriginalPrice(),"The product price is incorrect");
        softAssert.assertAll();
    }
}
