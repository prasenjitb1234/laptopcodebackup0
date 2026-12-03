package opencarttest;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;

public class OpenCart {
 
	
	WebDriver driver;
	PageClass pc;
	
	
  @BeforeTest
  public void beforeTest() {
	  driver = new ChromeDriver();
	  pc = new PageClass(driver);
	  driver.get("https://demo.opencart.com/");
	  driver.manage().window().maximize();
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	
	  
  }

  @AfterTest
  public void afterTest() throws InterruptedException {
	  
	  Thread.sleep(5000);
	  driver.close();
  }
  
  @Test
  public void search() {
	  
	  pc.search_in();
	  
  }
  
  
  
  
  
  
  

}
