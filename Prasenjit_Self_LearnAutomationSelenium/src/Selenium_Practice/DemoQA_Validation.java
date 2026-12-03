package Selenium_Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
public class DemoQA_Validation {
	public static void main(String[] args) {
		
//		WebDriver driver = new ChromeDriver();
		WebDriver driver = new FirefoxDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		
		WebElement fname = driver.findElement(By.id("firstName"));
		fname.sendKeys("Prasenjit");
		
		WebElement lname = driver.findElement(By.id("lastName"));
		lname.sendKeys("Bhosale");
		
		WebElement email = driver.findElement(By.id("userEmail"));
		email.sendKeys("prasenjit@gmail.com");
		
		
		// radio button gender 
		
		driver.findElement(By.xpath("//*[@id=\"genterWrapper\"]/div[2]/div[1]/label")).click();
		
		WebElement phone = driver.findElement(By.id("userNumber"));
		phone.sendKeys("1234567890");
		
		// date of birth choose 
		
		driver.findElement(By.id("dateOfBirthInput")).click();
		
		WebElement year = driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[1]/div[2]/div[2]/select"));
		Select sel = new Select(year);
		sel.selectByValue("2003");
		
		WebElement month = driver.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div[2]/div[1]/div[2]/div[1]/select"));
		Select sel1 = new Select(month);
		sel1.selectByValue("5");
		
		driver.findElement(By.cssSelector("div[aria-label=\"Choose Friday, June 6th, 2003\"]")).click();
		
		
		// subjects 
		
		String subs[] = {"Maths","Phy","Co"};
		WebElement sub = driver.findElement(By.id("subjectsInput"));
		for(String s : subs) {
			sub.sendKeys(s);
			sub.sendKeys(Keys.ENTER);
		}
		
		// hobbies 
		driver.findElement(By.cssSelector("label[for=\"hobbies-checkbox-1\"]")).click();
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,400)");
		
		WebElement img = driver.findElement(By.id("uploadPicture"));
		img.sendKeys("C:\\Users\\prase\\Downloads\\alexandar_the_great.jpg");
		
	}
}
