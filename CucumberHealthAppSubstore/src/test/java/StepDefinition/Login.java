package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class Login {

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
	@When("^I enter username (.*)$")
	public void i_enter_username_username(String username) {
		pc.username_in(username);
	}

	@When("I enter password (.*)$")
	public void i_enter_password_password(String password) {
		pc.password_in(password);
	}
	@And("I click on the Login button")
	public void i_click_on_the_login_button() {
		pc.loginBtn_in();
	}
	@And("I scroll down to the SubStore menu")
	public void i_scroll_down_to_the_sub_store_menu() {
		pc.scrollTosubstore();
	}

	@And("I click on the SubStore module")
	public void i_click_on_the_sub_store_module() {
		pc.clickOnSubstore();
	}

	@Then("I should see that the SubStore module is present")
	public void i_should_see_that_the_sub_store_module_is_present() {
		boolean isDisplayed = driver.findElement(By.xpath("//a[@href=\"#/WardSupply\"]")).isDisplayed();
		Assert.assertTrue("SubStore module is not present", isDisplayed);
	}
}
