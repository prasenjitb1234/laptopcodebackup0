package Selenium_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZeroBankLoginValidation {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("http://zero.webappsecurity.com/login.html");
		driver.manage().window().maximize();

		System.out.println("Welcome to Zerobank login page !");

		{
			System.out.println("Check user is able to login with invalid credentials ");

		}

		driver.findElement(By.id("user_login")).click();
		driver.findElement(By.id("user_login")).sendKeys("user");

		driver.findElement(By.id("user_password")).click();
		driver.findElement(By.id("user_password")).sendKeys("fakePass");

		driver.findElement(By.cssSelector("input[id=\"user_remember_me\"]")).click();

		driver.findElement(By.name("submit")).click();
		Thread.sleep(3000);
		System.out.println("Login Unsuccessful");
		
		System.out.println("***********");

		System.out.println("Welcome to Zerobank login page !");

		{
			System.out.println("Check user is able to login with valid credentials ");

		}

		driver.findElement(By.id("user_login")).click();
		driver.findElement(By.id("user_login")).sendKeys("username");

		driver.findElement(By.id("user_password")).click();
		driver.findElement(By.id("user_password")).sendKeys("password");

		driver.findElement(By.cssSelector("input[id=\"user_remember_me\"]")).click();

		driver.findElement(By.name("submit")).click();
		Thread.sleep(3000);
		System.out.println("Login Successful");
		
		driver.close();

	}
}
