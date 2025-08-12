package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtils;

public class CheckoutPage {
public WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".buy-btn")
    WebElement checkoutBtn;
	
	@FindBy(xpath="//input[@id='firstNameInput']")
    WebElement txtFirstName;
	@FindBy(xpath="//input[@id='lastNameInput']")
    WebElement txtLastName;
	@FindBy(xpath="//input[@id='addressLine1Input']")
    WebElement txtAddress;
	@FindBy(xpath="//input[@id='provinceInput']")
    WebElement txtState;
	@FindBy(xpath="//input[@id='postCodeInput']")
    WebElement numPostalCode;
	
	@FindBy(xpath="//button[@id='checkout-shipping-continue']")
    WebElement submitBtn;
	
	@FindBy(xpath="//legend[@id='confirmation-message']")
    WebElement confirmatiomMsg;
	
	public void clickCheckoutButton()
	{
		checkoutBtn.click();
		WaitUtils.sleep(2000);
	}
	
	public void fillUserDetails(String fname, String lname, String address, String state, String pCode)
	{
		txtFirstName.sendKeys(fname);
		txtLastName.sendKeys(lname);
		txtAddress.sendKeys(address);
		txtState.sendKeys(state);
		numPostalCode.sendKeys(pCode);
		submitBtn.click();
		WaitUtils.sleep(2000);
	}
	
	public String isOrderPlaced()
	{
		return confirmatiomMsg.getText();
	}
	

}
