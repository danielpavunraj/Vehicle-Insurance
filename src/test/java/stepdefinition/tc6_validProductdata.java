package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.productData;
import utility.Report;
import utility.screenshot;

public class tc6_validProductdata extends Report{
	productData pd=new productData(hooks.driver);
	
	@When("User select valid start data and select valid insurance sum")
	public void user_select_valid_start_data_and_select_valid_insurance_sum() {
	   pd.selectStartdate();
	   pd.selectInsurancesum();
	}
	@When("select valid Damage Insurance and select valid Optional Products")
	public void select_valid_Damage_Insurance_and_select_valid_Optional_Products() {
	    pd.selectDamageinsurance();
	    pd.selectOptionalproduct();
	}
	@When("click next with valid product data")
	public void click_next_with_valid_product_data() {
	    pd.clickPNext();
	}
	@Then("System navigates to next price option module")
	public void system_navigates_to_next_price_option_module() throws IOException {
		Report.logger=Report.extent.startTest("Test6");
		String title=hooks.driver.getTitle();
		boolean expResult=true,actResult=title.equals("Select Price Option")? true:false;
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
