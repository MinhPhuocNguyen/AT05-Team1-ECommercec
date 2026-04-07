package Test.ProductDetailsTests;

import Base.BaseTest;
import Models.Product;
import Models.User;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class M12Test extends BaseTest {
    @Test
    @Description("Product information is displayed correctly in checkout process")
    public void verifyCheckOutPopupIsDisplayedWithCorrectItemInfor() {
        home.login(User.USER);

        productDetails = home.openFirstProductAvailable();

        Product expected = productDetails.getProductInfor();

        cart = productDetails.addProductToCart();

        int expectedTotal = cart.getTotalMoney();

        checkOut = cart.checkOutProduct();

        softAssert.assertTrue(checkOut.isCheckOutPopupDisplayed(), "The checkout popup is not displayed");
        softAssert.assertEquals(checkOut.getItemCount(),1,"The number of item in checkout is incorrect");

        Product actualProduct = checkOut.getProductByPosition(1);

        softAssert.assertEquals(actualProduct.getName(), expected.getName(), "The product name is incorrect");
        softAssert.assertEquals(actualProduct.getOriginalPrice(), expected.getOriginalPrice(), "The product price is incorrect");
        softAssert.assertEquals(actualProduct.getDiscountRate(), expected.getDiscountRate(), "The product discount is incorrect");
        softAssert.assertEquals(checkOut.getTotal(),expectedTotal,"The total money is incorrect");
        softAssert.assertAll();
    }
}
