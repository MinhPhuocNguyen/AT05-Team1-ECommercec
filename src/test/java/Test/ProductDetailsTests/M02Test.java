package Test.ProductDetailsTests;

import Models.Product;
import Base.BaseTest;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

import java.util.List;

public class M02Test extends BaseTest {
    @Test
    @Description("User can open product detai page after search")
    public void verifyUserCanViewProducDetailFromSearchResults() {

        Product target = home.getFirstProductAvailable();

        searchPopup = home.searchProduct(target.getName());

        List<Product> results = searchPopup.getProducts();
        softAssert.assertFalse(results.isEmpty(), "Search research is empty");

        productDetails = searchPopup.openProduct(target.getName());
        Product actual = productDetails.getProductInfor();

        softAssert.assertEquals(actual.getName(), target.getName(), "Product name is incorrect");
        softAssert.assertTrue(productDetails.isProductPriceDisplayed(), "Product price is not displayed");
        softAssert.assertTrue(productDetails.isProductDesciptionDisplayed(), "Product description is not displayed");
        softAssert.assertTrue(productDetails.isCommentSectionDisplayed(),"Comment section is not displayed");
        softAssert.assertTrue(productDetails.isAddToCartButtonDisplayed(),"Add to cart button is not displayed");
        softAssert.assertAll();
    }
}
