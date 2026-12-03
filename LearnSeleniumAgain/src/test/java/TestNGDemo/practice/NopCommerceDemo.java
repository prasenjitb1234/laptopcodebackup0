package TestNGDemo.practice;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;

public class NopCommerceDemo {
 
	WebDriver driver;
	PageClass pc;
	WebDriverWait wait;
	
	
  @BeforeTest
  public void beforeTest() {
	  
	  driver = new ChromeDriver();
	  driver.get("https://demo.nopcommerce.com/");
	  
	  driver.manage().window().maximize();
	  
	  pc = new PageClass(driver);
	  wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	  
	  
  }

  @Test
  public void register() {
	  
	  pc.register_in();
  }
  
  @Test
  public void login() {
	  
	  pc.loginUrl_in();
	  pc.login_in();
	  pc.password_in();
	  pc.loginbtn_in();
	  
	  
	  
  }
  
  
  
  
  @AfterTest
  public void afterTest() {
	  driver.close();
  }

}
