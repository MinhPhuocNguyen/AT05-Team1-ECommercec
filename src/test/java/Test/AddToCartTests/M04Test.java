package Test.AddToCartTests;
import Models.CartItems;
import Models.Product;
import Base.BaseTest;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class M04Test extends BaseTest {
    @Test
    @Description("User can add product to cart in product details page")
    public void verifyUserCanAddProductToCartSuccessInProductDetailsPage() {

        Product target = home.getFirstProductAvailable();

        searchPopup = home.searchProduct(target.getName());

        productDetails = searchPopup.openProduct(target.getName());

        Product expected = productDetails.getProductInfor();

        cart = productDetails.addProductToCart();

        softAssert.assertTrue(cart.isCartPopupDisplayed(), "Cart Popup is not displayed after adding product");
        softAssert.assertTrue(cart.isItemsListDisplayed(), "There is no product list in cart");

        CartItems actual = cart.getCartItemByPosition(1);

        softAssert.assertEquals(actual.getProduct().getName(), expected.getName(), "The product name is not correct");
        softAssert.assertEquals(actual.getProduct().getDiscountRate(), expected.getDiscountRate(), "The product discount is not correct");
        softAssert.assertEquals(actual.getProduct().getOriginalPrice(), expected.getOriginalPrice(), "The Unit price is not correct");
        softAssert.assertEquals(cart.getItemTotalByPosition(1), cart.getTotalMoney(), "The price total is not equal to total money");
        softAssert.assertEquals(actual.getQuantity(),1, "The item quantity is incorrect");

        cart.closeCart();
        softAssert.assertEquals(productDetails.menu().getItemCountInCart(), 1, "The item count is incorrect");
        softAssert.assertAll();
    }
}
