package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Pages.BaseTest;
import Pages.CartPage;
import Pages.LoginPage;
import Pages.ProductPage;
import Utils.ConfigReader;

public class AddToCartTest extends BaseTest{
	static CartPage cartPage;
	static ProductPage productPage;
	
	LoginPage loginPage;

	@BeforeTest
	public void beforeTest() {
	    String ApplicationURL = ConfigReader.getProperty("AppURL");
	    BaseTest.launchBrowser(ApplicationURL);

	    // Initialize all page objects
	    LoginPage loginPage = PageFactory.initElements(BaseTest.driver, LoginPage.class);
	    productPage = PageFactory.initElements(BaseTest.driver, ProductPage.class);
	    cartPage = PageFactory.initElements(BaseTest.driver, CartPage.class);

	}

	@Test(priority = 4)
	public void addSingleItemToCart() throws InterruptedException {
	    test = Report.createTest("Add Single Item");

	    String product = ConfigReader.get("Product1");

	    // Add product to cart
	    productPage.addProductToCartByName(product);

	    // Wait until cart quantity updates to "1"
	    new WebDriverWait(BaseTest.driver, Duration.ofSeconds(15))
	        .until(ExpectedConditions.textToBePresentInElementLocated(
	            By.xpath("//span[@class='bag__quantity']"), "1"
	        ));

	    // Validate
	    cartPage.getCartItemCount();
	    cartPage.assertCartQuantity("1");

	    test.pass("Single item added to cart successfully");
	    cartPage.closeCart();
	    System.out.println("Single item added to cart.");
	}

@Test(priority = 5)
public static void addMultipleItemsToCart(){
	test = Report.createTest("Add Multiple Items");
	String[] products = {
	ConfigReader.get("Product2"),
	ConfigReader.get("Product3"),
	ConfigReader.get("Product4")
};
	productPage.addMultipleProductsToCart(products);
	cartPage.getCartItemCount();
	cartPage.assertCartQuantity("4");
	test.pass("Multiple items added to cart successfully");
	System.out.println("Multiple items Added to Cart");
}

@Test(priority = 6)
public void removeItemsFromCart() {
	test = Report.createTest("Remove Items");
	cartPage.openCart();
	cartPage.removeItemsFromCart();
	cartPage.getCartItemCount();
	cartPage.assertCartQuantity("0");
	test.pass("Multiple items Removed from cart successfully");
	System.out.println("All items Removed from Cart");
}

//@BeforeTest
//public void beforeTest() {
//cartPage = PageFactory.initElements(BaseTest.driver, CartPage.class);
//productPage = PageFactory.initElements(BaseTest.driver, ProductPage.class);
//}


@AfterTest
public void afterTest() {
}
}

	
