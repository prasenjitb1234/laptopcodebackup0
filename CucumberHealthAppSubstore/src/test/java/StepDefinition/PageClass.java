package StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PageClass {

	WebDriver driver;

	public PageClass(WebDriver driver) {
		this.driver = driver;
	}

	By usernameField = By.xpath("//input[@id=\"username_id\"]");
	By passwordField = By.xpath("//input[@id=\"password\"]");
	By loginBtn = By.xpath("//button[@id=\"login\"]");
	By substoreModule = By.xpath("//a[@href=\"#/WardSupply\"]");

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

	public void loginBtn_in() {
		driver.findElement(loginBtn).click();
	}

	public void scrollTosubstore() {
		WebElement substore = driver.findElement(substoreModule);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", substore);
	}
	
	public void clickOnSubstore() {
		driver.findElement(substoreModule).click();
	}

}
