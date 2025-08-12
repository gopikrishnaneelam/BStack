package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import testBase.BaseClass;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;

public class AddToCartTest extends BaseClass{
	LoginPage loginPage;
	ProductPage productPage;
	CartPage cartPage;
	
	@Test(priority = 4)
	public void addSingleItemToCart()
	{
		loginPage = new LoginPage(driver);
		loginPage.login("demouser", "testingisfun99");
	    productPage = new ProductPage(driver);
		productPage.addSingleProductToCart();
		cartPage = new CartPage(driver);
		int item = cartPage.getCartCount();
		System.out.println("Total Items added to cart: "+ item);
		Assert.assertEquals(item, 1);
		System.out.println("Single Item added to Cart");
		
	}
	
	@Test(priority = 5)
	public void addMultipleItemsToCart()
	{
		loginPage = new LoginPage(driver);
		loginPage.login("demouser", "testingisfun99");
	    productPage = new ProductPage(driver);
		productPage.addMultipleProductsToCart(3);
		cartPage = new CartPage(driver);
		int items = cartPage.getCartCount();
		System.out.println("Total Items added to cart: "+ items);
		Assert.assertEquals(items, 3);
		System.out.println("Multiple Items added to Cart");
	}
	
	@Test(priority = 6)
	public void removeItemFromCart()
	{
		loginPage = new LoginPage(driver);
		loginPage.login("demouser", "testingisfun99");
	    productPage = new ProductPage(driver);
		productPage.addSingleProductToCart();
		cartPage = new CartPage(driver);
		cartPage.removeProductFromCart();
		Assert.assertEquals(cartPage.getCartCount(), 0, "Item was not removed from the cart");
		System.out.println("Item was removed from Cart");
	}
}
