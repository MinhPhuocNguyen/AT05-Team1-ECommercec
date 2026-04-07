package Test.AddToCartTests;

import Base.BaseTest;
import Models.CartItems;
import Models.Product;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class M06Test extends BaseTest {
    @Test
    @Description("User can add product to cart in Homepage")
    public void verifyUserAddProductSuccessFromHomePage() {

        Product target = home.getFirstProductAvailable();

        cart = home.addFirstProductAvailableToCart();

        CartItems actual = cart.getCartItemByPosition(1);

        softAssert.assertEquals(cart.countCartItems(), 1, "The number of item in cart list is incorrect");
        softAssert.assertEquals(actual.getProduct().getName(), target.getName(), "The product name is incorrect");
        softAssert.assertEquals(actual.getProduct().getOriginalPrice(), target.getOriginalPrice(), "The product price is incorrect");
        softAssert.assertEquals(cart.getTotalMoney(), cart.getItemTotalByPosition(1), "The cart subtotal is not equal to item total");

        cart.closeCart();

        softAssert.assertEquals(home.menu().getItemCountInCart(),1,"Cart count is incorrect");
    }
}
