package Base;

import Pages.HomePage;
import Pages.Popup.*;
import Pages.ProductDetailsPage;
import Pages.UserProfilePage;
import Utils.AllureUtils;
import Utils.DriverUtils;
import io.qameta.allure.Attachment;
import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.ITest;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.asserts.SoftAssert;

import java.io.ByteArrayInputStream;

@Listeners({AllureTestNg.class})
public class BaseTest {
    protected HomePage home;
    protected ProductDetailsPage productDetails;
    protected UserProfilePage userProfile;
    protected LoginPopup login;
    protected SearchPopup searchPopup;
    protected CartPopup cart;
    protected CheckOutPopup checkOut;
    protected CheckoutSuccessPopup checkoutSuccess;
    protected SoftAssert softAssert;


    @BeforeMethod
    public void setUp() {
        // Set up the test environment
        DriverUtils.initDriver();
        DriverUtils.getDriver().get("http://14.176.232.213/mobilevn/");
        home = new HomePage(DriverUtils.getDriver());
        softAssert = new SoftAssert();
    }


    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            // Ghi lại screenshot trước khi quit driver
            attachScreenshot("Failed Step Screenshot");
        }
        // Tear down the test environment
        DriverUtils.quitDriver();
    }

    @Attachment(value = "{0}", type = "image/png")
    public byte[] attachScreenshot(String name) {
        WebDriver driver = DriverUtils.getDriver();
        if (driver == null) {
            return new byte[0];
        }
        try {
            return ((TakesScreenshot) DriverUtils.getDriver()).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            return new byte[0];
        }
    }

}
