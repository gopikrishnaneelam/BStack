package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import testBase.BaseClass;

public class LoginTest extends BaseClass{
	LoginPage loginPage;
	
	@Test(priority = 1)
    public void loginWithValidCredentials() {
		loginPage = new LoginPage(driver);
        loginPage.login("demouser", "testingisfun99");
        String res = loginPage.isSignSuccessfull();
        Assert.assertEquals(res, "demouser", "Login failed!");
        System.out.println("USer Successfully LoggedIn");
        System.out.println("Test Passed");
    }
	
	@Test(priority = 2)
    public void loginWithInvalidCredentials() {
		loginPage = new LoginPage(driver);
        loginPage.login("demouser", "Password");
        String res = loginPage.isErrorDisplayed();
        Assert.assertEquals(res, "Invalid Password", "Login failed!");
        System.out.println("Test Passed");
    }
	
	@Test(priority = 3)
	public void loginWithEmptyCredentials()
	{
		loginPage = new LoginPage(driver);
		loginPage.loginWithNoData();
		String message = loginPage.errorWithUsernameDisplayed();
		Assert.assertEquals(message, "Invalid Username", "Login failed!");
		System.out.println("Test Passed");
		
	}
	
}
