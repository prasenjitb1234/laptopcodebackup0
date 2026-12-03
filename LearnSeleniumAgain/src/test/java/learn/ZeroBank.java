package learn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZeroBank {
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://zero.webappsecurity.com/login.html");
		
		driver.manage().window().maximize();
		
		// login
		
		WebElement email = driver.findElement(By.id("user_login"));
		email.sendKeys("username");
		
		WebElement pass = driver.findElement(By.id("user_password"));
		pass.sendKeys("password");
		
		WebElement checkbox = driver.findElement(By.id("user_remember_me"));
		checkbox.click();
		
		WebElement submit = driver.findElement(By.name("submit"));
		submit.click();
		
		
		Thread.sleep(2000);
		
		
		driver.close();
		System.out.println("connection closed ");
		
		
	}
}
