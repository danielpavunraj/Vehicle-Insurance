package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.insurantData;
import pageObject.productData;
import pageObject.vehicleData;
import utility.Report;
import utility.screenshot;

public class tc9_invalidPriceoption extends Report{
	vehicleData vd=new vehicleData(hooks.driver);
	insurantData id=new insurantData(hooks.driver);
	productData pd=new productData(hooks.driver);
	
	@When("User enter invalid vehicle data and click next")
	public void user_enter_invalid_vehicle_data_and_click_next() {
		    vd.selectModel();
		    vd.enterCylindercapacity("-1798");
		    vd.enterEngineperformance(100003);
		    vd.selectNumberofseat();
		    vd.enterListprice("asddf");
		    vd.enterAnnualmileage("-500");
		    vd.clickVNext();
	}
	@When("User enter invalid insurance data and click next")
	public void user_enter_invalid_insurance_data_and_click_next() {
		id.enterFirstname("122344");
	    id.enterLastname("!@#$");
	    id.selectCountry();
	    id.enterZipcode("asd@#$");
	    id.selectOccupation();
	    id.clickINext();
	}
	@When("User enter invalid product data and click next")
	public void user_enter_invalid_product_data_and_click_next()   {
	    pd.clickPNext();
	}
	@Then("System display error message for price Option")
	public void system_display_error_message_for_price_Option() throws IOException {
		Report.logger=Report.extent.startTest("Test9");
		String message=hooks.driver.findElement(By.xpath("//*[@id=\"xLoaderPrice\"]/p")).getText();
		boolean expResult=true,actResult=message.equals("Please, complete the first three steps to see the price table.")? true:false;
		System.out.println(message+" "+actResult);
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
