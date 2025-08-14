package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Pages.BaseTest;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.LoginPage;
import Pages.ProductPage;
import Utils.ConfigReader;
import Utils.WaitUtils;


public class CheckoutTest extends BaseTest {
    ProductPage productPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;
    LoginPage loginPage;

    @Test(priority = 7)
    public void checkOutWithNoItems() {
        test = Report.createTest("Checkout With No Items");

        // Ensure cart is open first
        cartPage.openCart();

        cartPage.getCartItemCount();
        cartPage.assertCartQuantity("0");

        cartPage.continueShopping();
        productPage.verifyProductPage();
        test.pass("Checkout with empty cart handled successfully.");
    }

    @Test(priority = 8)
    public void properCheckOut() {
        test = Report.createTest("Proper Checkout");

        // Add item, open cart, then checkout
        String product = ConfigReader.get("Product8");
        productPage.addProductforCheckout(product);

        cartPage.openCart();
        cartPage.checkoutClick();

        checkoutPage.checkoutForm();
        checkoutPage.clickOnSubmit();
        checkoutPage.successmessageValidation();

        test.pass("Proper checkout flow completed and validated.");
    }

    @BeforeTest
    public void beforeTest() {
        String url = ConfigReader.get("AppURL");
        BaseTest.launchBrowser(url);

        // Init all POMs (including LoginPage!)
        productPage  = PageFactory.initElements(BaseTest.driver, ProductPage.class);
        cartPage     = PageFactory.initElements(BaseTest.driver, CartPage.class);
        checkoutPage = PageFactory.initElements(BaseTest.driver, CheckoutPage.class);
        loginPage    = PageFactory.initElements(BaseTest.driver, LoginPage.class);

        // Login once before running checkout tests
        loginPage.signin();
        loginPage.loginwithValidData();
    }

    @AfterTest
    public void afterTest() {
        BaseTest.closeBrowser();
    }
}
