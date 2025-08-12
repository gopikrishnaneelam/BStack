package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtils;

public class LoginPage {
	
	public WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "username")
    WebElement drpUsername;
	
	@FindBy(id="react-select-2-input")
    WebElement txtUsername;
	
	@FindBy(id = "password")
    WebElement drpPassword;
	
	@FindBy(id="react-select-3-input")
    WebElement txtPassword;

    @FindBy(id = "login-btn")
    WebElement loginBtn;
    
//    @FindBy(xpath="//span[@id='signin']")
//    WebElement logoutBtn;
    
    @FindBy(xpath="//span[normalize-space()='demouser']")
    WebElement loginUser;
    
    @FindBy(xpath="//h3[normalize-space()='Invalid Password']")
    WebElement txtErrorMessage;
    
    @FindBy(xpath="//h3[@class='api-error']")
    WebElement txtErrorMsg;
    
    
    public void login(String username, String password) {
    	drpUsername.click();
    	txtUsername.sendKeys(username);
    	txtUsername.sendKeys(Keys.ENTER);
    	
        drpPassword.click();
        txtPassword.sendKeys(password);
        txtPassword.sendKeys(Keys.ENTER);
        
     // Wait and click login button
        WaitUtils.waitForClickable(driver, loginBtn);
        loginBtn.click();
        WaitUtils.sleep(2000);
        
    }
    
    public void loginWithNoData() {
    	loginBtn.click();
    	WaitUtils.waitForVisibility(driver, txtErrorMsg);
    }
    
    public String isSignSuccessfull()
    {
    	return loginUser.getText();
    }
    public String isErrorDisplayed()
    {
    	return txtErrorMessage.getText();
    }
    public String errorWithUsernameDisplayed()
    {
    	return txtErrorMsg.getText();
    }
}
