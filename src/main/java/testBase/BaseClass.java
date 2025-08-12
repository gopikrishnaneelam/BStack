package testBase;


import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;
import utils.WaitUtils;
import utils.WebDriverFactory;

public class BaseClass {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void setup() {
	    driver = WebDriverFactory.getDriver(ConfigReader.get("browser"));
	    driver.get(ConfigReader.get("url"));
	    driver.manage().window().maximize();
	    WaitUtils.sleep(2000);
	}
	@AfterMethod
	public void tearDown() {
	    driver.quit();
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}
}
