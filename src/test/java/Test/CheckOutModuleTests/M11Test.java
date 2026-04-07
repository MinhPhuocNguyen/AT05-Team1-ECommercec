package Test.CheckOutModuleTests;

import Base.BaseTest;
import Models.Product;
import Models.User;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

public class M11Test extends BaseTest {
    @Test
    @Description("Customer information is diplayed correctly in checkout process")
    public void verifyTheCustomrInforIsDisplayedInCheckOutPopup() {

        // Login as a regular user
        home.login(User.USER);

        userProfile = home.openProfile();

        User userInforExpected = userProfile.getUserInfor();

        userProfile.backToHome();

        // Search for a product and open its details page
        Product target = home.getFirstProductAvailable();

        searchPopup = home.searchProduct(target.getName());

        productDetails = searchPopup.openProduct(target.getName());

        cart = productDetails.addProductToCart();

        checkOut = cart.checkOutProduct();

        Assert.assertEquals(checkOut.getUserName(), userInforExpected.getName(), "The name displayed in the checkout popup is incorrect");
        Assert.assertEquals(checkOut.getEmail(), userInforExpected.getEmail() , "The email displayed in the checkout popup is incorrect");
        Assert.assertEquals(checkOut.getPhoneNumber(), userInforExpected.getPhone(), "The phone number displayed in the checkout popup is incorrect");
        Assert.assertEquals(checkOut.getAddress(),userInforExpected.getAddress(), "The address displayed in the checkout popup is incorrect");
        // Verify the password field are empty
        Assert.assertEquals(checkOut.getPassword(),"","Password field is not empty");
    }
}
