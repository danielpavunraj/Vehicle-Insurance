package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.homePage;
import pageObject.vehicleData;
import utility.Report;
import utility.screenshot;

public class tc2_validVehicledata extends Report{

	 vehicleData vd=new vehicleData(hooks.driver);
	@When("User select make")
	public void user_select_make(){
	    vd.selectMake();
	}
	@When("select model")
	public void select_model() {
		vd.selectModel();
	}

	@When("enter valid Cylinder Capacity {string}")
	public void enter_valid_Cylinder_Capacity(String capacity) {
	    vd.enterCylindercapacity(capacity);
	}
	@When("enter valid Engine Performance\"{int}\"")
	public void enter_valid_Engine_Performance(Integer performance){
	    vd.enterEngineperformance(performance);
	}
	@When("select valid date of manufactor")
	public void select_valid_date_of_manufactor() {
	    vd.selectDateofmanufacture();
	}
	@When("select number of seat")
	public void select_number_of_seat() {
	    vd.selectNumberofseat();
	}
	@When("enter valid list price {string}")
	public void enter_valid_list_price(String price) {
	    vd.enterListprice(price);
	}
	@When("enter valid Annual Mileage {string}")
	public void enter_valid_Annual_Mileage(String mileage){
		vd.enterAnnualmileage(mileage);
	}
	@When("click next with valid data")
	public void click_next_with_valid_data() {
	    vd.clickVNext();
	}
	@Then("System navigate to next page")
	public void system_navigate_to_next_page() throws IOException {
		Report.logger=Report.extent.startTest("Test2");
		String fname=hooks.driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[2]/div[1]/label")).getText();
		boolean expResult=true,actResult=fname.equals("First Name")? true:false;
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
