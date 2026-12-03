package learn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class FirstTry {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		driver.manage().window().maximize();
		
		String expectedUrl = "https://demo.nopcommerce.com/";
		String actualUrl = driver.getCurrentUrl();
		
		Thread.sleep(2000);
		
		if(expectedUrl.equals(actualUrl)) {
			System.out.println("URL Validation Successful");
		}
		else {
			System.out.println("URL Validation NOT Successful");
		}
		
		driver.close();
		
		
		
	}
}
