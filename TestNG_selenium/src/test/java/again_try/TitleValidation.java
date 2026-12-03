package again_try;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class TitleValidation {

	WebDriver driver;

	@BeforeTest
	public void beforeTest() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);

	}

	@Test(priority = 1)
	public void titlevalidation() {

		String expectedTitle = "Electronics, Cars, Fashion, Collectibles & More | eBay";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(expectedTitle, actualTitle, "Title validation failed");

	}

	@Test(priority = 2)
	public void urlvalidation() {
		String expectedUrl = "https://www.ebay.com/";
		String actualUrl = driver.getCurrentUrl();
		Assert.assertEquals(expectedUrl, actualUrl, " Url validation failed ");

	}

	@AfterTest
	public void afterTest() {

		driver.quit();
	}

}
