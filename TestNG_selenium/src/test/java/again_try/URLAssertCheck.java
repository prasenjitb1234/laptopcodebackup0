package again_try;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class URLAssertCheck {
  
	WebDriver driver;
	
	@Test
	public void beforeTest() throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
				
		
		
	}
	
	@Test
	public void urlcheck() throws InterruptedException{
	
		
		String expectedUrl = "https://www.ebay.com/";
		String actualUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedUrl, actualUrl," Url validation failed ");
		Thread.sleep(3000);
		
	}
	

}
