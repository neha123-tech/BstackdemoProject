package Pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import Utils.WaitUtils;

public class CartPage {
private By quantityLocator = By.xpath("//span[@class='bag__quantity']");
private By removeItemLocator = By.xpath("//div[@class='shelf-item__del']");
private By cartOpenLocator = By.cssSelector(".bag.bag--float-cart-closed");
private By closebuttonLocator = By.xpath("//div[@class='float-cart__close-btn']");
private By continueShoppingBTNLocator = By.xpath("//div[@class='buy-btn']");
private By checkoutButtonLocator = By.cssSelector(".buy-btn");

	public void removeItemsFromCart() {
WaitUtils.LocatorClickable(removeItemLocator);
List<WebElement> removeButtons = BaseTest.driver.findElements(removeItemLocator);
for(WebElement removeBTN : removeButtons) {
WaitUtils.ElementClickable1(removeBTN);
removeBTN.click();
}
}
	
	public int getCartItemCount() {
WebElement quantityElement = WaitUtils.VisibilityofLocator(quantityLocator);
String quantity = quantityElement.getText().trim();
System.out.println("The total number of items in the cart: " + quantity);
return Integer.parseInt(quantity);
}
	
	public void openCart() {
	    // Wait for and click the cart icon
	    WebElement openCartButton = WaitUtils.VisibilityofLocator(cartOpenLocator);
	    openCartButton.click();
	    System.out.println("Clicked cart icon to open");

	    // Wait for the "Your Cart" heading to appear (ensures panel is open)
//	    WaitUtils.VisibilityofLocator(By.xpath("//h2[contains(text(),'Your Cart')]"));
//	    System.out.println("Cart is now open");
	}

	
	public void closeCart() {
WebElement closebutton = WaitUtils.VisibilityofLocator(closebuttonLocator);
BaseTest.JSClick(closebutton);
WaitUtils.ElementInvisibilityByLocator(closebuttonLocator);
try {
Thread.sleep(500);
} catch (InterruptedException e) {
e.printStackTrace();
}
}
	
public void assertCartQuantity(String expected) {
WebElement quantity = WaitUtils.VisibilityofLocator(quantityLocator);
Assert.assertEquals(quantity.getText().trim(), expected, "Cart quantity mismatch!");
}

public void continueShopping() {
WebElement shoppingButton =WaitUtils.VisibilityofLocator(continueShoppingBTNLocator);
shoppingButton.click();
}

public void checkoutClick() {
    // Ensure cart is open before trying to click checkout
    WaitUtils.VisibilityofLocator(By.xpath("//h2[contains(text(),'Your Cart')]"));

    WebElement ckbtn = WaitUtils.VisibilityofLocator(checkoutButtonLocator);
    String text = ckbtn.getText().trim();
    System.out.println("Button name: " + text);

    Assert.assertEquals(text, "CHECKOUT", "This is not a checkout button");
    ckbtn.click();
    System.out.println("User able to click on checkout");
}

}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

