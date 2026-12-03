package StepDefinition;

import org.openqa.selenium.By;

public class DoctorPageClassLocators {
	
	// Doctor Locators : 
	
	By outPatientBtn = By.xpath("(//a[@href=\"#/Doctors/OutPatientDoctor\"])[2]");
	By inPatientDepartmentBtn = By.xpath("(//a[@href=\"#/Doctors/InPatientDepartment\"])[2]");
	
//	outPatient > newPatient searchBar : 
	By searchBar1 = By.xpath("(//input[@id=\"quickFilterInput\" and @class=\"searchtbx ng-star-inserted\"])[3]");
	
	
	
	
	
	
}
