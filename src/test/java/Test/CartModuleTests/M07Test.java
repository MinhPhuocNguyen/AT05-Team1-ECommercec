package Test.CartModuleTests;

import Base.BaseTest;
import Models.CartItems;
import Models.Product;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class M07Test extends BaseTest {
    @Test
    @Description("User can add product to cart multiple time in Homepage")
    public void verifyUserCanAddProductToCartMuiltipleTimeInHome() {

        Product target = home.getFirstProductAvailable();

        cart = home.addFirstProductAvailableToCart();

        CartItems actual = cart.getCartItemByPosition(1);

        //Verify item added is correct
        softAssert.assertEquals(cart.countCartItems(),1,"There number of item row displayed in cart is incorrect");
        softAssert.assertEquals(actual.getProduct().getName(), target.getName(), "The product name is incorrect");
        softAssert.assertEquals(actual.getProduct().getOriginalPrice(), target.getOriginalPrice(), "The product price is incorrect");
        softAssert.assertEquals(actual.getQuantity(),1,"The item quantity must be exactly 1");
        softAssert.assertEquals(cart.getTotalMoney(), cart.getItemTotalByPosition(1), "The cart subtotal is not equal to item total");

        cart.closeCart();

        cart = home.addFirstProductAvailableToCart();

        actual = cart.getCartItemByPosition(1);
        //Verify item information is correct after adding one more time
        softAssert.assertEquals(cart.countCartItems(), 1, "There number item row displayed in cart is incorrect");
        softAssert.assertEquals(actual.getProduct().getName(), target.getName(), "The product name is incorrect");
        softAssert.assertEquals(actual.getProduct().getOriginalPrice(), target.getOriginalPrice(), "The product price is incorrect");
        softAssert.assertEquals(actual.getQuantity(),2,"The item quantity must be exactly 1");
        softAssert.assertEquals(cart.getTotalMoney(), cart.getItemTotalByPosition(1), "The cart subtotal is not equal to item total");

        cart.closeCart();
        softAssert.assertEquals(home.menu().getItemCountInCart(),1,"The cart count is incorrect");
        softAssert.assertAll();
    }
}
