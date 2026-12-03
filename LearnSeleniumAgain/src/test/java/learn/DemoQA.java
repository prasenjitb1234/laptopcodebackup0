package learn;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQA {
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		
		WebElement fname = driver.findElement(By.id("firstName"));
		fname.sendKeys("Prasenjit");
		
		WebElement lname = driver.findElement(By.id("lastName"));
		lname.sendKeys("Bhosale");
		
		WebElement email = driver.findElement(By.id("userEmail"));
		email.sendKeys("prasenjitdemo@gmail.com");
		
		Thread.sleep(2000);
		driver.close();
		
		driver.findElement(By.xpath("//*[@id=\"genterWrapper\"]/div[2]/div[1]/label")).click();
		
		WebElement phone = driver.findElement(By.id("userNumber"));
		phone.sendKeys("12345");
		
		
		Thread.sleep(5000);
		
	}
}
