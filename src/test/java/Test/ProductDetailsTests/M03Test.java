package Test.ProductDetailsTests;

import Base.BaseTest;
import Models.Product;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class M03Test extends BaseTest {
    @Test
    @Description("User can open product details page from Homepage")
    public void verifyUserCanViewProductDetailsFromProductListOnHomePage() {

        Product target = home.getFirstProductAvailable();

        productDetails = home.openFirstProductAvailable();
        Product actual = productDetails.getProductInfor();

        softAssert.assertEquals(actual.getName(), target.getName(), "The product name is incorrect");
        softAssert.assertEquals(actual.getOriginalPrice(), target.getOriginalPrice(), "The product price is incorrect");
        softAssert.assertTrue(productDetails.isProductDesciptionDisplayed(), "Product description is not displayed");
        softAssert.assertTrue(productDetails.isCommentSectionDisplayed(),"Comment section is not displayed");
        softAssert.assertTrue(productDetails.isAddToCartButtonDisplayed(), "Add to cart button is not displayed");
        softAssert.assertAll();
    }
}
