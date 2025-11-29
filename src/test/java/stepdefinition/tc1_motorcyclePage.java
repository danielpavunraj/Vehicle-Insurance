package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.homePage;
import utility.Report;
import utility.screenshot;

public class tc1_motorcyclePage extends Report{
	String oldurl,newurl;
	homePage hp;
	@Given("User in home page")
	public void user_in_home_page() {
	    hp=new homePage(hooks.driver);
	    oldurl=hooks.driver.getCurrentUrl();
	    
	}
	@When("User click the Motorcycle link")
	public void user_click_the_Motorcycle_link() {
	    hp.clickMotorcycle();
	    newurl=hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("selectedinsurance"))).getText();
	}
	@Then("System navigate to Motorcycle Page")
	public void system_navigate_to_Motorcycle_Page() throws IOException {
		Report.logger=Report.extent.startTest("Test1");
	    boolean expResult=true,actResult=(oldurl.equals(newurl)? false:true);
	    System.out.println(actResult);
	    try {
	    assertEquals(actResult,expResult);
	    logger.log(LogStatus.PASS, "Test is pass");
	    Allure.step("Valid Login Passed");
	    }
	    catch(AssertionError e) {
	    	logger.log(LogStatus.FAIL, "Test is Fail");
	    	e.getMessage();
	    	screenshot.bugScreenshot(hooks.driver);
	    	Allure.addAttachment("Valid Login Failed", e.getMessage());
	    	//throw e;
	    }
	    finally {
	    	extent.endTest(logger);
	    }
	}



}
