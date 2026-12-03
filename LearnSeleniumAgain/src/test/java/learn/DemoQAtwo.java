package learn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoQAtwo {
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		
		
		WebElement fname = driver.findElement(By.id("firstName"));
		fname.sendKeys("peter");
		
		WebElement lname = driver.findElement(By.id("lastName"));
		lname.sendKeys("parker");
		
		WebElement email = driver.findElement(By.id("userEmail"));
		email.sendKeys("peter@gmail.com");
		
		WebElement maleRadio = driver.findElement(By.cssSelector("label[for=\"gender-radio-1\"]"));
		maleRadio.click();
		
		WebElement phone = driver.findElement(By.id("userNumber"));
		phone.sendKeys("1234567890");
		
		
		// date of birth 
		
		WebElement dateOfBirth = driver.findElement(By.id("dateOfBirthInput"));
		dateOfBirth.click();
		
		WebElement yearDropdown = driver.findElement(By.className("react-datepicker__year-select"));
		
		Select selectYear = new Select(yearDropdown);
		selectYear.selectByVisibleText("2003");
		
		// select month
		
		
		Thread.sleep(2000);
		
		
		
		driver.close();
	}
}
