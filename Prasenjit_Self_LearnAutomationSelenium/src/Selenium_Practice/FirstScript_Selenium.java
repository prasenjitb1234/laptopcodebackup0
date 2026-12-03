package Selenium_Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript_Selenium {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("This is my First Automation Script");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();

		String expectedurl = "https://www.selenium.dev/";
		String actualurl = driver.getCurrentUrl();

		Thread.sleep(3000);

		if (expectedurl.equals(actualurl)) {
			System.out.println("Url Validation Successful");
		} else {
			System.out.println("url validation not successful");
		}

		driver.close();
		System.out.println("Page Load successfully");

	}

}
