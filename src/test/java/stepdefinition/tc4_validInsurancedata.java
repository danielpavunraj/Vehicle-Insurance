package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.insurantData;
import utility.Report;
import utility.screenshot;

public class tc4_validInsurancedata extends Report{
	insurantData id=new insurantData(hooks.driver);
	
	@When("User enter valid First Name {string} and enter valid last name {string}")
	public void user_enter_valid_First_Name_and_enter_valid_last_name(String fname, String lname) {
	    id.enterFirstname(fname);
	    id.enterLastname(lname);
	}
	@When("select valid dob and select valid country")
	public void select_valid_dob_and_select_valid_country() {
	    id.selectDOB();
	    id.selectCountry();
	}
	@When("enter valid zipcode {string} and select valid occupation and select valid hobbies")
	public void enter_valid_zipcode_and_select_valid_occupation_and_select_valid_hobbies(String zipcode) {
	    id.enterZipcode(zipcode);
	    id.selectOccupation();
	    id.selectHobby();
	}
	@When("click next with valid insurant data")
	public void click_next_with_valid_insurant_data() {
	    id.clickINext();
	}
	@Then("System navigates to next product data module")
	public void system_navigates_to_next_product_data_module() throws IOException {
		Report.logger=Report.extent.startTest("Test4");
		String title=hooks.driver.getTitle();
		boolean expResult=true,actResult=title.equals("Enter Product Data")? true:false;
		System.out.println(title+" "+actResult);
		try {
		assertEquals(actResult, expResult);
		logger.log(LogStatus.PASS, "Test is pass");
		Allure.step("Valid Login Passed");
		}
		catch(AssertionError e) {
			logger.log(LogStatus.FAIL, "Test is Fail");
			screenshot.bugScreenshot(hooks.driver);
			Allure.addAttachment("Valid Login Failed", e.getMessage());
			//throw e;
		}
		finally {
			extent.endTest(logger);
		}
	}
	
}
