package Test.SearchModuleTests;

import Base.BaseTest;
import Models.Product;
import io.qameta.allure.Description;
import org.testng.Assert;

import org.testng.annotations.Test;

public class M01Test extends BaseTest {
    @Test
    @Description("User can search product")
    public void verifyUserCanSearchProductSuccess() {
        //Verify search bar is usable
        Assert.assertTrue(home.isSearchBarUsable(),"Search bar is not visible and enabled");

        Product target = home.getFirstProductAvailable();

        searchPopup = home.searchProduct(target.getName());

        attachScreenshot("Cart after adding product");

        //Verify search result is empty or not
        Assert.assertTrue(searchPopup.isSearchListDisplayed(),"Search research is empty");
        //Verify user can search success
        Assert.assertTrue(searchPopup.isSearchResultValid(target.getName()), "Search result contain invalid product");
    }
}
