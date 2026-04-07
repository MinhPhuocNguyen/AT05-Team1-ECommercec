package Test.CartModuleTests;

import Base.BaseTest;
import Models.CartItems;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class M08Test extends BaseTest {
    @Test
    @Description("User can increase product quantity in cart")
    public void verifyUserCanIncreaseItemQuantityInCartSucess() {

        cart = home.addFirstProductAvailableToCart();

        CartItems target = cart.getCartItemByPosition(1);

        //Verify item information displayed in cart before increasing quantity
        softAssert.assertEquals(cart.countCartItems(),1,"There number of item row displayed in cart is incorrect");
        softAssert.assertEquals(target.getQuantity(), 1, "The product quantity is incorrect");
        softAssert.assertEquals(cart.getTotalMoney(),cart.getItemTotalByPosition(1),"The cart subtotal is not equal to item total");


        cart.changeQuantityItemAtPosition(1, 2);

        CartItems actual = cart.getCartItemByPosition(1);

        //Verify item information displayed in cart after increasing quantity
        softAssert.assertEquals(cart.countCartItems(),1,"There number of item row displayed in cart is incorrect");
        softAssert.assertEquals(actual.getQuantity(), 2, "The product quantity is incorrect");
        softAssert.assertEquals(cart.getItemTotalByPosition(1), actual.calculateExpectedItemTotal(), "The product total is incorrect");
        softAssert.assertEquals(cart.getTotalMoney(), cart.getItemTotalByPosition(1),"The cart subtotal is not equal to item total");

        cart.closeCart();
        softAssert.assertEquals(home.menu().getItemCountInCart(),1,"The cart count is incorrect");
        softAssert.assertAll();
    }
}
