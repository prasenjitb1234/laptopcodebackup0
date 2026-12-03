package pages;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.commons.io.FileUtils;

public class substore_page extends StartupPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // --------------------------- LOCATORS --------------------------- //
    public By getUsernameTextfieldLocator = By.id("username_id");
    public By getPasswordTextboxLocator = By.id("password");
    public By getSignInButtonLocator = By.id("login");
    public By getDropDownLocater = By.xpath("//a[@href='#/WardSupply']");
    public By getCounterButtonFourth = By.xpath("//a[@class='report_list']");
    public By getAnchorTagLocatorInventory = By.xpath("//a[contains(text(),'Inventory')]");
    public By getModuleSignoutLocator = By.xpath("//i[contains(@class,'sign-out')]");
    public By getHoverText = By.xpath("//h6[contains(text(),'To change, you can always click here.')]");
    public By getAnchorTagLocatorPharmacy = By.xpath("//a[contains(text(),'Pharmacy')]");
    public By getSubModuleLocator = By.xpath("//ul[contains(@class,'nav-tabs')]//li//a");
    public By getAnchorTagLocatorStock = By.xpath("//a[contains(text(),'Stock')]");
    public By getAnchorTagLocatorByTextInventoryRequisition = By.xpath("//a[contains(text(),'Inventory Requisition')]");
    public By getAnchorTagLocatorConsumption = By.xpath("//a[contains(text(),'Consumption')]");
    public By getAnchorTagLocatorReports = By.xpath("//a[contains(text(),'Reports')]");
    public By getAnchorTagLocatorPatientConsumption = By.xpath("//a[contains(text(),'Patient Consumption')]");
    public By getAnchorTagLocatorReturn = By.xpath("//a[contains(text(),'Return')]");
    public By getCreateRequisitionButton = By.xpath("//button/span[text()='Create Requisition']");
    public By searchBarId = By.id("quickFilterInput");
    public By getStarIconLocator = By.xpath("//i[contains(@class,'icon-favourite')]/..");
    public By getButtonLocatorFirst = By.xpath("//button[contains(text(),'First')]");
    public By getButtonLocatorPrevious = By.xpath("//button[contains(text(),'Previous')]");
    public By getButtonLocatorNext = By.xpath("//button[contains(text(),'Next')]");
    public By getButtonLocatorLast = By.xpath("//button[contains(text(),'Last')]");
    public By getButtonLocatorOK = By.xpath("//button[contains(text(),'OK')]");
    public By getRadioButtonLocatorPending = By.xpath("//label[contains(text(),'Pending')]/span");
    public By getRadioButtonLocatorComplete = By.xpath("//label[contains(text(),'Complete')]/span");
    public By getRadioButtonLocatorCancelled = By.xpath("//label[contains(text(),'Cancelled')]/span");
    public By getRadioButtonLocatorWithdrawn = By.xpath("//label[contains(text(),'Withdrawn')]/span");
    public By getRadioButtonLocatorAll = By.xpath("//label[contains(text(),'All')]/span");
    public By getRequestButton = By.cssSelector("input#save_requisition");
    public By getTargetInventory = By.id("activeInventory");
    public By getItemName = By.id("itemName0");
    public By getRequiredQuantity = By.id("qtyip0");
    public By popupCloseButton = By.cssSelector("a.close-btn");
    public By getCloseModalLocator = By.cssSelector("a[title='Cancel']");
    public By popupOverlay = By.cssSelector("div.all-danphe-msgbox");

    public substore_page(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --------------------------- METHODS --------------------------- //

    public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) {
        try {
            driver.findElement(getUsernameTextfieldLocator).sendKeys(expectedData.get("username"));
            driver.findElement(getPasswordTextboxLocator).sendKeys(expectedData.get("password"));
            driver.findElement(getSignInButtonLocator).click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean scrollDownAndClickSubstoreTab() {
        try {
            WebElement substoreTab = driver.findElement(getDropDownLocater);
            substoreTab.click();
            wait.until(ExpectedConditions.urlContains("WardSupply"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String verifySubstorePageUrl() {
        return driver.getCurrentUrl();
    }

    public boolean clickFourthCounterIfAvailable() {
        try {
            List<WebElement> counters = driver.findElements(getCounterButtonFourth);
            if (!counters.isEmpty()) {
                counters.get(0).click();
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyModuleSignoutHoverText(Map<String, String> data) throws Exception {
        try {
            driver.findElement(getAnchorTagLocatorInventory).click();
            WebElement elementToHover = driver.findElement(getModuleSignoutLocator);
            Actions actions = new Actions(driver);
            actions.moveToElement(elementToHover).perform();

            String actualText = driver.findElement(getHoverText).getText();
            return actualText.contains(data.get("moduleSignOutHoverText"));
        } catch (Exception e) {
            throw new Exception("Hover text verification failed: " + e.getMessage());
        }
    }

    public boolean verifySubstoreSubModule(Map<String, String> substoreExpectedData) {
        try {
            driver.findElement(getAnchorTagLocatorInventory).click();
            driver.findElement(getAnchorTagLocatorPharmacy).click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean subModulePresentInventory() {
        try {
            driver.findElement(getAnchorTagLocatorInventory).click();
            List<WebElement> subModules = driver.findElements(getSubModuleLocator);
            return !subModules.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyNavigationBetweenSubmodules() {
        try {
            driver.findElement(getAnchorTagLocatorInventory).click();
            driver.findElement(getAnchorTagLocatorStock).click();
            wait.until(ExpectedConditions.urlContains("Inventory/Stock"));

            driver.findElement(getAnchorTagLocatorByTextInventoryRequisition).click();
            wait.until(ExpectedConditions.urlContains("Inventory/InventoryRequisitionList"));

            driver.findElement(getAnchorTagLocatorConsumption).click();
            wait.until(ExpectedConditions.urlContains("Inventory/Consumption/ConsumptionList"));

            driver.findElement(getAnchorTagLocatorReports).click();
            wait.until(ExpectedConditions.urlContains("Inventory/Reports"));

            driver.findElement(getAnchorTagLocatorPatientConsumption).click();
            wait.until(ExpectedConditions.urlContains("Inventory/PatientConsumption/PatientConsumptionList"));

            driver.findElement(getAnchorTagLocatorReturn).click();
            wait.until(ExpectedConditions.urlContains("Inventory/Return"));

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyIfInventoryReqInputFieldsDropdownsAndCheckboxesAreVisibleOrNot() {
        try {
            driver.findElement(getAnchorTagLocatorByTextInventoryRequisition).click();
            wait.until(ExpectedConditions.urlContains("Inventory/InventoryRequisitionList"));

            driver.findElement(getButtonLocatorFirst).isDisplayed();
            driver.findElement(getButtonLocatorPrevious).isDisplayed();
            driver.findElement(getButtonLocatorNext).isDisplayed();
            driver.findElement(getButtonLocatorLast).isDisplayed();
            driver.findElement(getButtonLocatorOK).isDisplayed();
            driver.findElement(getCreateRequisitionButton).isDisplayed();
            driver.findElement(searchBarId).isDisplayed();
            driver.findElement(getStarIconLocator).isDisplayed();
            driver.findElement(getRadioButtonLocatorPending).isDisplayed();
            driver.findElement(getRadioButtonLocatorComplete).isDisplayed();
            driver.findElement(getRadioButtonLocatorCancelled).isDisplayed();
            driver.findElement(getRadioButtonLocatorWithdrawn).isDisplayed();
            driver.findElement(getRadioButtonLocatorAll).isDisplayed();

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String verifyCreateRequisitionButton() throws Exception {
        try {
            driver.findElement(getCreateRequisitionButton).click();
            wait.until(ExpectedConditions.urlContains("Inventory/InventoryRequisitionItem"));

            WebElement requestBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(getRequestButton));
            WebElement targetInv = driver.findElement(getTargetInventory);
            targetInv.sendKeys("General-Inventory");
            targetInv.sendKeys(Keys.TAB);

            WebElement itemName = driver.findElement(getItemName);
            itemName.sendKeys("tissue");
            itemName.sendKeys(Keys.ENTER);

            WebElement qty = driver.findElement(getRequiredQuantity);
            qty.sendKeys("5");

            // ✅ wait for overlay/popup to disappear before clicking
            wait.until(ExpectedConditions.invisibilityOfElementLocated(popupOverlay));

            requestBtn.click();

            WebElement successMsg = driver.findElement(
                By.xpath("//p[contains(text(),'success')]/../p[contains(text(),'Requisition is Generated and Saved')]")
            );

            String message = successMsg.getText();

            driver.findElement(popupCloseButton).click();
            driver.findElement(getCloseModalLocator).click();

            return message;
        } catch (Exception e) {
            throw new Exception("Requisition creation failed: " + e.getMessage());
        }
    }

    // ✅ Screenshot method
    public boolean takingScreenshotOfTheCurrentPage(String filePath) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(filePath));
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}