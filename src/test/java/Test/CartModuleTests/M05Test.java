package Test.CartModuleTests;

import Base.BaseTest;
import Models.CartItems;
import Models.Product;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class M05Test extends BaseTest {
    @Test
    @Description("User can increase product quantity by adding multiple time in product details page")
    public void verifyUserCanIncreaseProductQuantityByAddProductMultipleToCarInDetailsPage() {

        Product target = home.getFirstProductAvailable();

        searchPopup = home.searchProduct(target.getName());

        productDetails = searchPopup.openProduct(target.getName());

        Product expected = productDetails.getProductInfor();

        cart = productDetails.addProductToCart();

        CartItems actual1 = cart.getCartItemByPosition(1);

        //Verify cart is displayed and item list is displayed
        softAssert.assertTrue(cart.isCartPopupDisplayed(), "Cart Popup is not displayed after adding product");
        softAssert.assertTrue(cart.isItemsListDisplayed(), "There is no product list in cart");
        //Verify item information is correct and item quantity is 1
        softAssert.assertEquals(actual1.getProduct().getName(), expected.getName(), "The product name is not correct");
        softAssert.assertEquals(actual1.getProduct().getDiscountRate(), expected.getDiscountRate(), "The product discount is not correct");
        softAssert.assertEquals(actual1.getProduct().getOriginalPrice(), expected.getOriginalPrice(), "The Unit price is not correct");
        softAssert.assertEquals(cart.getItemTotalByPosition(1), cart.getTotalMoney(), "The price total is not equal to total money");
        softAssert.assertEquals(actual1.getQuantity(),1, "The item quantity is incorrect");

        cart.closeCart();
        productDetails.addProductToCart();
        CartItems actual2 = cart.getCartItemByPosition(1);
        //Verify item quantity is increase by 2
        softAssert.assertEquals(actual2.getQuantity(),2,"The item quantity is incorrect");
        softAssert.assertEquals(cart.getItemTotalByPosition(1), actual2.calculateExpectedItemTotal(), "The item total is incorrect");
        softAssert.assertEquals(cart.getTotalMoney(),cart.getItemTotalByPosition(1),"The total money is not equal item total");
        softAssert.assertAll();
    }
}
