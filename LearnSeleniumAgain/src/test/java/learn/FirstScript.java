package learn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class FirstScript {
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.selenium.dev/");
		driver.manage().window().maximize();
		
		String expectedUrl = "https://www.selenium.dev/";
		String actualUrl = driver.getCurrentUrl();
		
		Thread.sleep(2000);
		
		if(expectedUrl.equals(actualUrl)) {
			System.out.println("URL Validation Successful !");
			
		}
		else {
			System.out.println("URL Validation NOT Successful !");
		}
		
		driver.close();
	}
}
