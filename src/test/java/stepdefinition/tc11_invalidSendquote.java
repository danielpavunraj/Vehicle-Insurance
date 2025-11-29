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
import pageObject.sentquotePage;
import pageObject.vehicleData;
import utility.Report;
import utility.screenshot;

public class tc11_invalidSendquote extends Report{
	vehicleData vd=new vehicleData(hooks.driver);
	insurantData id=new insurantData(hooks.driver);
	productData pd=new productData(hooks.driver);
	priceOption po=new priceOption(hooks.driver);
	sentquotePage sq=new sentquotePage(hooks.driver);
	
	
	@When("User enter invalid vehicle data and and  insurance data and product data click next")
	public void user_enter_invalid_vehicle_data_and_and_insurance_data_and_product_data_click_next() {
		vd.selectMake();
	    vd.selectModel();
	    vd.enterCylindercapacity("1798");
	    vd.enterEngineperformance(103);
	    vd.selectDateofmanufacture();
	    vd.selectNumberofseat();
	    vd.enterListprice("22500");
	    vd.enterAnnualmileage("12500");
	    vd.clickVNext();
	    id.enterFirstname("Durga");
	    id.enterLastname("Devi");
	    id.selectDOB();
	    id.selectCountry();
	    id.enterZipcode("77531");
	    id.selectOccupation();
	    id.selectHobby();
	    id.clickINext();
	    pd.selectStartdate();
	    pd.selectInsurancesum();
	    pd.selectDamageinsurance();
	    pd.selectOptionalproduct();
	    pd.clickPNext();
	}
	@When("select invalid price option and click next")
	public void select_invalid_price_option_and_click_next() {
		po.selectPrice();
	    po.clickPONext();
	}
	@When("enter invalid data for mail and click send")
	public void enter_invalid_data_for_mail_and_click_send(){
		sq.enterEmail("test123.com");
		sq.enterPhonenumber("1239");
		sq.enterUsername("@#$123");
		sq.enterPassword("st@123");
		sq.enterConfirmpassword("Tst@123");
		sq.clickSend();
	}

	@Then("System displayed error messgage for send quote")
	public void system_displayed_error_messgage_for_send_quote() throws IOException {
		Report.logger=Report.extent.startTest("Test11");
		String expResult="Not finished yet...",
		actResult=hooks.driver.findElement(By.xpath("/html/body/div[4]/h2")).getText();
		try {
		assertEquals(actResult, expResult);
		logger.log(LogStatus.PASS, "Tests is pass");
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
