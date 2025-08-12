package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtils;

public class CartPage {
	public WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".shelf-item__del")
    WebElement removeProduct;

    @FindBy(css = ".bag__quantity")
    WebElement cartQuantity;

    public int getCartCount() {
        return Integer.parseInt(cartQuantity.getText());
    }
    
    public void removeProductFromCart()
    {
    	removeProduct.click();
    	WaitUtils.sleep(2000);
    	
    }
    
    public void clickCart()
    {
    	cartQuantity.click();
    }

}
