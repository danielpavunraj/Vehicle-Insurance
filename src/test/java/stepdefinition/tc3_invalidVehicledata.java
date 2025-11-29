package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.vehicleData;
import utility.Report;
import utility.screenshot;

public class tc3_invalidVehicledata extends Report {
	vehicleData vd=new vehicleData(hooks.driver);
	@When("User select make and select model")
	public void user_select_make_and_select_model() throws InterruptedException  {
	    vd.selectMake();
	    vd.selectModel();
	}
	@When("enter invalid Cylinder Capacity {string} and enter invalid Engine Performance\"{int}\"")
	public void enter_invalid_Cylinder_Capacity_and_enter_invalid_Engine_Performance(String capacity, Integer performance) {
	    vd.enterCylindercapacity(capacity);
	    vd.enterEngineperformance(performance);
	}
	@When("select invalid date of manufactor and select number of seat")
	public void select_invalid_date_of_manufactor_and_select_number_of_seat() {
	    vd.selectDateofmanufacture();
	    vd.selectNumberofseat();
	}
	@When("enter invalid list price {string} and enter invalid Annual Mileage {string}")
	public void enter_invalid_list_price_and_enter_invalid_Annual_Mileage(String price, String mileage) {
	    vd.enterListprice(price);
	    vd.enterAnnualmileage(mileage);
	}
	@When("click next with invalid data")
	public void click_next_with_invalid_data() {
		vd.clickVNext();
	}
	@Then("System display error message")
	public void system_display_error_message() throws IOException {
		Report.logger=Report.extent.startTest("Test3");
		String fname=hooks.driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[2]/div[1]/label")).getText();
		System.out.println(fname);
		boolean expResult=true,actResult=!fname.equals("First Name")? true:false;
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
