package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.BaseClass;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;

public class CheckoutTest extends BaseClass{
	//WebDriver driver;
	LoginPage loginPage;
	ProductPage productPage;
	CartPage cartPage;
	CheckoutPage checkoutPage;
	
	@Test(priority=7)
	public void  placeOrderWithValidDetails()
	{
		loginPage = new LoginPage(driver);
		loginPage.login("demouser", "testingisfun99");
	    productPage = new ProductPage(driver);
		productPage.addSingleProductToCart();
		cartPage = new CartPage(driver);
		checkoutPage = new CheckoutPage(driver);
		checkoutPage.clickCheckoutButton();
		checkoutPage.fillUserDetails("David", "Lee", "18918 Citation Rd", "Alaska", "99577");
		String orderMsg = checkoutPage.isOrderPlaced();
		System.out.println(orderMsg);
		Assert.assertEquals(orderMsg, "Your Order has been successfully placed.");
		System.out.println("Test Passed");
		
	}
	
	@Test(priority=8)
	public void  checkoutFlowWithoutAddingItems()
	{
		loginPage = new LoginPage(driver);
		loginPage.login("demouser", "testingisfun99");
		cartPage = new CartPage(driver);
		cartPage.clickCart();
		checkoutPage = new CheckoutPage(driver);
		checkoutPage.clickCheckoutButton();
		Assert.assertEquals(cartPage.getCartCount(), 0);
		System.out.println("User remains in Product Page");
		System.out.println("Test Passed");
		
	}
	
}
