package StepDefinition;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class PatientModuleStep {

    WebDriver driver;
    PageClass pc;

    @Given("I am logged in with username {string} and password {string}")
    public void i_am_logged_in_with_username_and_password(String username, String password) {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://healthapp.yaksha.com/");

        pc = new PageClass(driver);
        pc.username_in(username);
        pc.password_in(password);
        pc.loginbtn_in();
    }

    @When("I expand the Patient Module")
    public void i_expand_the_patient_module() {
        pc.goToPatientPage();
    }

    @Then("the sub-module {string} should be visible")
    public void the_sub_module_should_be_visible(String subModule) {
        if (subModule.equalsIgnoreCase("Search Patient")) {
            pc.verifySearchPatientVisible();
        } else if (subModule.equalsIgnoreCase("Register Patient")) {
            pc.verifyRegisterPatientVisible();
        }
    }
}
