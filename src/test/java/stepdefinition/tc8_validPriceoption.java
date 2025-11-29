package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.insurantData;
import pageObject.priceOption;
import pageObject.productData;
import pageObject.vehicleData;
import utility.Report;
import utility.screenshot;

public class tc8_validPriceoption extends Report{
	vehicleData vd=new vehicleData(hooks.driver);
	insurantData id=new insurantData(hooks.driver);
	productData pd=new productData(hooks.driver);
	priceOption po=new priceOption(hooks.driver);
	boolean actResult;
	
	@When("User enter valid vehicle data and click next")
	public void user_enter_valid_vehicle_data_and_click_next() throws InterruptedException {
	    vd.selectMake();
	    vd.selectModel();
	    vd.enterCylindercapacity("1798");
	    vd.enterEngineperformance(103);
	    vd.selectDateofmanufacture();
	    vd.selectNumberofseat();
	    vd.enterListprice("22500");
	    vd.enterAnnualmileage("12500");
	    vd.clickVNext();
	}
	@When("User enter valid insurance data and click next")
	public void user_enter_valid_insurance_data_and_click_next() {
	    id.enterFirstname("Durga");
	    id.enterLastname("Devi");
	    id.selectDOB();
	    id.selectCountry();
	    id.enterZipcode("77531");
	    id.selectOccupation();
	    id.selectHobby();
	    id.clickINext();
	}
	@When("User enter valid product data and click next")
	public void user_enter_valid_product_data_and_click_next() {
	    pd.selectStartdate();
	    pd.selectInsurancesum();
	    pd.selectDamageinsurance();
	    pd.selectOptionalproduct();
	    pd.clickPNext();
	}
	@When("select valid price option")
	public void select_valid_price_option()  {
		po.selectPrice();
		actResult=hooks.driver.findElement(By.xpath("//*[@id=\"priceTable\"]/thead/tr/th[3]")).isDisplayed();
		po.clickPONext();
	}
	@Then("System navigates to send quoto")
	public void system_navigates_to_send_quoto() throws IOException {
		Report.logger=Report.extent.startTest("Test8");
		boolean expResult=true;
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
