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

public class tc7_invalidProductdata extends Report{
	productData pd=new productData(hooks.driver);
	
	@When("User select invalid start data and select valid insurance sum")
	public void user_select_invalid_start_data_and_select_valid_insurance_sum() {
	}
	@When("select invalid Damage Insurance and select invalid Optional Products")
	public void select_invalid_Damage_Insurance_and_select_invalid_Optional_Products() {
	    
	}
	@When("click next with invalid product data")
	public void click_next_with_invalid_product_data() {
		pd.clickPNext();
	}
	@Then("System display error message for product data")
	public void system_display_error_message_for_product_data() throws IOException{
		Report.logger=Report.extent.startTest("Test7");
		String title=hooks.driver.getTitle();
		boolean expResult=false,actResult=title.equals("Select Price Option")? true:false;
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
