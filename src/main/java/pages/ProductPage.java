package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtils;

public class ProductPage {
		public WebDriver driver;
		
		public ProductPage(WebDriver driver)
		{
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(css = ".shelf-item")
	    List<WebElement> totalProducts;

	    @FindBy(css = ".shelf-item__buy-btn")
	    List<WebElement> addToCartButtons;

	    public void addSingleProductToCart() {
	        addToCartButtons.get(0).click();
	        WaitUtils.sleep(2000);
	    }

	    public void addMultipleProductsToCart(int count) {
	        for (int i = 0; i < count && i < addToCartButtons.size(); i++) {
	            addToCartButtons.get(i).click();
	        }
	    }

}
