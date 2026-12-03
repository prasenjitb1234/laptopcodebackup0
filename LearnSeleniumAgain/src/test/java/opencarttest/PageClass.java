package opencarttest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageClass {	
	
	WebDriver driver;
	
	
	public PageClass(WebDriver driver) {
		this.driver= driver;	}
	
	
	
	// locators 
	
	// search locator 
	
	By searchbar = By.xpath("//input[@name=\"search\"]");
	
	By searchbtn = By.xpath("//button[@class=\"btn btn-light btn-lg\"]");
	
	
	// functions 
	
	public void search_in() {
		driver.findElement(searchbar).click();
		driver.findElement(searchbar).sendKeys("Phone");
		driver.findElement(searchbtn).click();
	}
	

}
