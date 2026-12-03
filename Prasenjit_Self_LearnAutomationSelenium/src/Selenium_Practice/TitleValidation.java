package Selenium_Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleValidation {
	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		
		String expectedTitle = "Selenium";
		String actualTitle = driver.getTitle();
		
		
		Thread.sleep(3000);
		if(expectedTitle.equals(actualTitle)) {
			System.out.println("Title Validation Successful");
		}
		else {
			System.out.println("Title validation not successful");
		}
		
		driver.close();
		
	}
}
