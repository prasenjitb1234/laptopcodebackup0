package StepDefinition;



import java.time.Duration;
import java.util.List;
import java.util.Arrays;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.Assert;

import io.cucumber.java.en.*;

public class SubStoreSteps {

    WebDriver driver;

    @Given("I am logged in as a valid user")
    public void i_am_logged_in_as_a_valid_user() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://healthapp.yaksha.com/");

        // login
        driver.findElement(By.id("username_id")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("pass123");
        driver.findElement(By.id("login")).click();
    }

    @When("I click on the SubStore module from the main navigation menu")
    public void i_click_on_the_sub_store_module_from_the_main_navigation_menu() {
        WebElement substore = driver.findElement(By.xpath("//a[@href='#/WardSupply']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", substore);
        substore.click();
    }

    @Then("I should see the heading {string}")
    public void i_should_see_the_heading(String expectedHeading) {
        WebElement heading = driver.findElement(By.xpath("//span[contains(text(),'Select your Substore')]"));
        Assert.assertEquals("Heading text mismatch!", expectedHeading, heading.getText().trim());
    }

    @Then("I should see all the expected sub-module tiles displayed")
    public void i_should_see_all_the_expected_sub_module_tiles_displayed() {
        
        List<String> expectedTiles = Arrays.asList(
            "Accounts",
            "male ward Substore",
            "Store two",
            "SubStore1",
            "SubStore3"
        );

        for (String tile : expectedTiles) {
            WebElement tileElement = driver.findElement(By.xpath("//div[contains(text(),'" + tile + "')]"));
            Assert.assertTrue(tile + " tile is not displayed!", tileElement.isDisplayed());
        }
    }
}

