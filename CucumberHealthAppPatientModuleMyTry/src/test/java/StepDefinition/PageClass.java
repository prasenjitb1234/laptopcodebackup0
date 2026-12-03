package StepDefinition;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class PageClass {

    WebDriver driver;

    public PageClass(WebDriver driver) {
        this.driver = driver;
    }

    // locators
    By usernamefield = By.id("username_id");
    By passwordfield = By.id("password");
    By loginbtn = By.id("login");

    // patient navigation
    By patientBtn = By.xpath("//span[@class='title' and text()='Patient']");

    // sub-modules on patient page
    By searchPatientBtn = By.xpath("(//a[@href='#/Patient/SearchPatient'])[2]");
    By registerPatientBtn = By.xpath("(//a[@href='#/Patient/RegisterPatient'])[2]");
    By searchPatientSubModule = By.xpath("//a[@href='#/Patient/SearchPatient']");
    By searchTextbox = By.xpath("//input[@placeholder='Search (Minimum 3 Character)']");

    public void username_in(String username) {
        driver.findElement(usernamefield).sendKeys(username);
    }

    public void password_in(String password) {
        driver.findElement(passwordfield).sendKeys(password);
    }

    public void loginbtn_in() {
        driver.findElement(loginbtn).click();
    }

    // navigate to Patient page
    public void goToPatientPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement patient = wait.until(ExpectedConditions.elementToBeClickable(patientBtn));
        patient.click();
    }

    // sub-module verifications
    @SuppressWarnings("deprecation")
	public void verifySearchPatientVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchPatientBtn));
        Assert.assertTrue("'Search Patient' button is not visible!", search.isDisplayed());
    }

    @SuppressWarnings("deprecation")
	public void verifyRegisterPatientVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement register = wait.until(ExpectedConditions.visibilityOfElementLocated(registerPatientBtn));
        Assert.assertTrue("'Register Patient' button is not visible!", register.isDisplayed());
    }
}
