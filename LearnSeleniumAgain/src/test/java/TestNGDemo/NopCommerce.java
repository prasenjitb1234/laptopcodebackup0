package TestNGDemo;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;

public class NopCommerce {

	WebDriver driver;

	
	
	@BeforeTest
	public void beforeTest() {

		driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();

	}
	
	
	@Test
	public void login() throws InterruptedException {
		
		WebElement loginUrl = driver.findElement(By.cssSelector("a[class=\"ico-login\"]"));
		loginUrl.click();
		
		Thread.sleep(2000);
		
		WebElement email = driver.findElement(By.id("Email"));
		email.sendKeys("peter123@gmail.com");
		
		
		WebElement password = driver.findElement(By.id("Password"));
		password.sendKeys("peter@123");
		
		WebElement loginbtn = driver.findElement(By.linkText("Log in"));
		loginbtn.click();
		
		
		
	}
	
	@Test
	public void search() throws InterruptedException {
		
		WebElement searchbar = driver.findElement(By.xpath("//input[@id=\"small-searchterms\"]"));
		searchbar.sendKeys("iphone");
		
		Thread.sleep(2000);
		
		WebElement searchbtn = driver.findElement(By.linkText("Search"));
		searchbtn.click();
		
		Thread.sleep(2000);
		
		
	}
	
	
	@Test
	public void categoryNavigation() throws InterruptedException {
		
		Actions act = new Actions(driver);
		
		WebElement electronics = driver.findElement(By.linkText("Electronics"));
		
		
		act.moveToElement(electronics).build().perform();
		
		Thread.sleep(2000);
		
		WebElement camera = driver.findElement(By.xpath("//div//a[@href=\"/camera-photo\"]"));
		act.moveToElement(camera).build().perform();
		camera.click();
		
		Thread.sleep(2000);
		
	}

	
	
	
	
	@AfterTest
	public void afterTest() throws InterruptedException {

		Thread.sleep(2000);
		driver.close();
	}

}
