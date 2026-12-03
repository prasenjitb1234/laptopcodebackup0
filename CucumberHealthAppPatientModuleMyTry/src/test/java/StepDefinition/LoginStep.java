package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;


public class LoginStep {

	WebDriver driver;
	PageClass pc;

	@Given("I am on the login page")
	public void i_am_on_the_login_page() {
		driver = new ChromeDriver();
		driver.get("https://healthapp.yaksha.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		pc = new PageClass(driver);

	}

	
	@When("^I enter username (.*) and password (.*)$")
	public void i_enter_username_and_password(String username, String password) {
	    pc.username_in(username);
	    pc.password_in(password);
	}


	@And("I click on the Login button")
	public void i_click_on_the_login_button() {
		pc.loginbtn_in();
	}

	@And("I validate title of home page")
	public void i_validate_title_of_home_page() {
		String expectedTitle = "DanpheHealth";
		String actualTitle = driver.getTitle();
		
		System.out.println("Page title is: " + actualTitle);

		Assert.assertEquals("Title mismatch !", expectedTitle, actualTitle);

	}

	@And("I validate URL of home page")
	public void i_validate_url_of_home_page() {

		String expectedUrl = "https://healthapp.yaksha.com/Home/Index#/";
		String actualUrl = driver.getCurrentUrl();

		Assert.assertEquals("Url Mismatch !", expectedUrl, actualUrl);

	}

	@Then("successfully login and validated homepage")
	public void successfully_login_and_validated_homepage() {

		driver.close();
	}
}
