package StepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStep {

	WebDriver driver;
	PageClass pc;

	@Given("Login page should open in default browser")
	public void login_page_should_open_in_default_browser() {
		driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		pc = new PageClass(driver);
	}

	@When("^Page Loads click on username and enter (.*)$")
	public void page_loads_click_on_username_and_enter_username(String username) {
		pc.username_in(username);
	}
	@And("^click on password and enter (.*)$")
	public void click_on_password_and_enter_password(String password) {
		pc.password_in(password);
	}

	@And("click on login button")
	public void click_on_login_button() {
		pc.login_in();
	}
	@Then("^successful and (.*)$")
	public void successful_and_status(String status) {

		boolean expected = Boolean.parseBoolean(status);

		boolean actual;

		try {
			actual = driver.getCurrentUrl().contains("inventory");
		} catch (Exception e) {
			actual = false;
		}
		if (expected != actual) {
			throw new AssertionError("Expected login: " + expected + " but got: " + actual);
		}

		driver.close();

	}

}
