package StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PageClass {
	
	WebDriver driver;
	
	public PageClass(WebDriver driver) {
		this.driver = driver;
	}
	
	
	//locators : 
	
	By usernameField = By.xpath("//input[@id=\"user-name\"]");
	By passwordField = By.xpath("//input[@id=\"password\"]");
	By loginbtn = By.xpath("//input[@id=\"login-button\"]");
	
	
	public void username_in(String username) {
		WebElement user = driver.findElement(usernameField);
		user.clear();
		user.sendKeys(username);
	}
	
	public void password_in(String password) {
		WebElement pass = driver.findElement(passwordField);
		pass.clear();
		pass.sendKeys(password);
	}
	
	public void login_in() {
		driver.findElement(loginbtn).click();
	}
	
	
	
	
}
