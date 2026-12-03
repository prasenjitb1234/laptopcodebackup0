package pages;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class appointment_Pages extends StartupPage {

//	TC-1 Locators
	By usernameTextbox = By.xpath("//input[@id=\"username_id\"]");
	By passwordTextbox = By.xpath("//input[@id=\"password\"]");
	By signInButton = By.xpath("//button[@id=\"login\"]");
	By appointmentModuleByElement = By
			.xpath("//a[@href=\"#/Appointment\"]/span[@class=\"title\" and text()=\"Appointment\"]");

//	TC-2 Locators
	By appointmentModuleToggleByElement = By
			.xpath("//a[@href=\"#/Appointment\"]/span[@class=\"title\" and text()=\"Appointment\"]");
	By selectCounterTitleNameByElement = By
			.xpath("//div[@class=\"caption custom-caption no-margin\"]/h3/span[text()=\"Select Counter\"]");
//	TC-3 Locators
	By selectCounterNewOneLinkByElement = By
			.xpath("//div[@class=\"counter-item\"]/h5[contains(normalize-space(.),\"New-1\")]");
	By newPatientButtonLinkByElement = By.xpath("//button[@id=\"btnNewPatient\"]");
	By patientInformationTextByElement = By.xpath("//h4[@data-target=\"#patient\"]");
//	TC-4 Locators
	By careOfPersonContactTextboxByElement = By.xpath("//input[@id=\"id_CareTaker_CareTakerContact\"]");
//	TC-5 Locators
	By careOfPersonTextboxByElement = By.xpath("//input[@id=\"id_CareTaker_CareTakerName\"]");
//	TC-6 Locators
	By printInvoiceButtonByElement = By.xpath("//input[@id=\"btnPrintInvoice\"]");
	By confirmButtonByElement = By.xpath("//button[@id=\"id_btn_confirm_confirmation\"]");
	By errorMessageOfLastNameTextboxByElement = By.xpath("//span[contains(text(),'Last Name is required')]");

	String pageName = this.getClass().getSimpleName();

	public appointment_Pages(WebDriver driver) {
		super(driver);
	}

	/**
	 * @Test1.1 Method: loginToHealthAppByGivenValidCredetial
	 * 
	 * @param expectedData A Map containing login credentials with keys "username"
	 *                     and "password"
	 * @description This method automates the login process by: - Waiting for the
	 *              username textbox and entering the provided username - Waiting
	 *              for the password textbox and entering the provided password -
	 *              Waiting for and clicking the Sign In button using JavaScript -
	 *              Verifying if the appointment module is displayed after login
	 * @return true if the appointment module is visible after login, false
	 *         otherwise
	 * @throws Exception if any step in the login process fails
	 * @author YAKSHA
	 */
	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception {

		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			driver.findElement(usernameTextbox).click();
			driver.findElement(usernameTextbox).sendKeys(expectedData.get("username"));

			driver.findElement(passwordTextbox).click();
			driver.findElement(passwordTextbox).sendKeys(expectedData.get("password"));

			driver.findElement(signInButton).click();

			WebElement appointmentmodule = driver.findElement(appointmentModuleByElement);
			return appointmentmodule.isDisplayed();

			// some code above

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}

	/**
	 * @Test1.2
	 * 
	 * @param none
	 * @description Retrieves and returns the current page title.
	 * @return The title of the current web page as a String
	 * @throws Exception if unable to retrieve the title
	 * @author YAKSHA
	 */
	public String verifyTitleOfThePage() throws Exception {
//		Write your logic here		
		return driver.getTitle();
	}

	/**
	 * @Test1.3
	 * 
	 * @param none
	 * @description Waits for a few seconds, retrieves, and returns the current page
	 *              URL. Logs the URL to the console for verification.
	 * @return The current URL of the web page as a String
	 * @throws Exception if unable to retrieve the URL or if any error occurs during
	 *                   execution
	 * @author YAKSHA
	 */
	public String verifyURLOfThePage() throws Exception {
//		Write your logic here		
		return driver.getCurrentUrl();
	}

	/**
	 * @Test2
	 * 
	 * @param none
	 * @description Checks if the Appointment module is present and interacts with
	 *              it. If present, it clicks the module and verifies if the counter
	 *              title popup page is displayed. Returns the title of the popup
	 *              page.
	 * @return The text of the "Select Counter" title.
	 * @throws Exception if any element interaction fails during the process
	 * @author YAKSHA
	 */
	public String verifyAppointmentModuleIsPresent() throws Exception {
//		Write your logic here

		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			driver.findElement(appointmentModuleByElement).click();

			WebElement selectCounterTitle = wait
					.until(ExpectedConditions.visibilityOfElementLocated(selectCounterTitleNameByElement));

			return selectCounterTitle.getText();

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	/**
	 * @Test3
	 * 
	 * @param none
	 * @description Checks if the "Select Counter New One" link is present and
	 *              clicks it. Then waits for the "New Patient" button, clicks it,
	 *              and retrieves the title of the "Patient Information" section.
	 * @return The text from the "Patient Information" section if present, otherwise
	 *         an empty string
	 * @throws Exception if any element is not found or an interaction fails during
	 *                   execution
	 * @author YAKSHA
	 */
	public String verifyButtonAndTextIsPresent() throws Exception {

		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			WebElement selectcounternewone = wait
					.until(ExpectedConditions.elementToBeClickable(selectCounterNewOneLinkByElement));
			selectcounternewone.click();

			WebElement newPatientLinkbtn = wait
					.until(ExpectedConditions.elementToBeClickable(newPatientButtonLinkByElement));
			newPatientLinkbtn.click();

			WebElement patientinfo = wait
					.until(ExpectedConditions.elementToBeClickable(patientInformationTextByElement));

			return patientinfo.getText();

		} catch (Exception e) {
			e.printStackTrace();
			return "";

		}

	}

	/**
	 * @Test4
	 * @param none
	 * @description Scrolls to the bottom of the page after ensuring the "Patient
	 *              Information" section is visible. Then waits for the "Care Of
	 *              Person Contact" textbox to be located, verifies its visibility,
	 *              clicks it, highlights the element, and confirms its presence.
	 * @return true if the "Care Of Person Contact" textbox is displayed and
	 *         highlighted successfully, false otherwise
	 * @throws Exception if any interaction with elements fails during execution
	 *                   author YAKSHA
	 */
	public Boolean scrollToBottomVerifyFieldAndHighlight() throws Exception {

//		Write your logic here		

		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,2000)");

			WebElement careOfPersonContact = wait
					.until(ExpectedConditions.visibilityOfElementLocated(careOfPersonContactTextboxByElement));

			js.executeScript("arguments[0].style.border='3px solid yellow'", careOfPersonContact);

			return careOfPersonContact.isDisplayed();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}

	/**
	 * @Test5
	 * @param none
	 * @description Waits for the "Care Of Person" textbox to be located and
	 *              verifies its visibility. Clicks on the textbox and retrieves the
	 *              value of its "placeholder" attribute.
	 * @return The placeholder text of the "Care Of Person" textbox if available,
	 *         otherwise an empty string
	 * @throws Exception if the element is not found or any interaction fails during execution
	 * @author YAKSHA
	 */
	public String verifyPlaceholderNameOfTexbox() throws Exception {
//		Write your logic here	
//		careOfPersonTextboxByElement

		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			WebElement careOfPersonTextbox = wait
					.until(ExpectedConditions.visibilityOfElementLocated(careOfPersonTextboxByElement));

			careOfPersonTextbox.click();

			String placeholderText = careOfPersonTextbox.getAttribute("placeholder");

			return placeholderText != null ? placeholderText : "";

		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}

	}

	/**
	 * @Test6
	 * @param none
	 * @description Clicks on the "Print Invoice" and "Confirm" buttons, then waits
	 *              for and retrieves the error message displayed for the "Last
	 *              Name" textbox.
	 * @return The error message text if present, otherwise an empty string
	 * @throws Exception if any element interaction or retrieval fails during  execution
	 * @author YAKSHA
	 */
	public String verifyErrorMessage() throws Exception {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript("window.scrollBy(0, document.body.scrollHeight)");

			WebElement printInvoiceBtn = wait
					.until(ExpectedConditions.elementToBeClickable(printInvoiceButtonByElement));
			printInvoiceBtn.click();

			WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmButtonByElement));
			confirmBtn.click();

			WebElement errorMsgElement = wait
					.until(ExpectedConditions.visibilityOfElementLocated(errorMessageOfLastNameTextboxByElement));

			return errorMsgElement.getText();

		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}
	}

}
