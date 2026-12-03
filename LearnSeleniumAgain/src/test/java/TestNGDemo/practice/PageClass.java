package TestNGDemo.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageClass {

	
	WebDriver driver;
	
	public PageClass(WebDriver driver) {
		this.driver = driver;
	}
	
	// locators  below 
	
	
	// register locators 
	
	By registerlink = By.xpath("//a[@class=\"ico-register\"]");
	
	By genderradio = By.xpath("//input[@id=\"gender-male\"]");
	
	By firstname = By.id("FirstName");
	By lastname = By.id("LastName");
	By email = By.id("Email");
	
	By password = By.id("Password");
	
	By confirmpassword = By.id("ConfirmPassword");
	
	By registerbtn = By.id("register-button");
	
	// login locators 
	
	By loginUrl = By.linkText("Log in");
	By loginbtn = By.xpath("//button[@class=\"button-1 login-button\"]");
	
	
	
//	*****************************
	
	public void register_in() {
		
		driver.findElement(registerlink).click();
		
		driver.findElement(genderradio).click();
		
		driver.findElement(firstname).click();
		driver.findElement(firstname).sendKeys("pavitra");
		
		driver.findElement(lastname).click();
		driver.findElement(lastname).sendKeys("prabhakar");
		
		driver.findElement(email).click();
		driver.findElement(email).sendKeys("pavitra@gmail.com");
		
		driver.findElement(password).click();
		driver.findElement(password).sendKeys("123456");
		
		driver.findElement(confirmpassword).click();
		driver.findElement(confirmpassword).sendKeys("123456");
		
		driver.findElement(registerbtn).click();
		
	}
	
	// login function 
	
	public void loginUrl_in() {
		driver.findElement(loginUrl).click();
	}
	
	public void login_in() {
		
		
		driver.findElement(email).click();
		driver.findElement(email).sendKeys("pavitra123@gmail.com");
	}
	
	public void password_in() {
		driver.findElement(password).click();
		driver.findElement(password).sendKeys("pavitra@123");
	}
	
	public void loginbtn_in() {
		driver.findElement(loginbtn).click();
	}
	
	
	
	
	
}
