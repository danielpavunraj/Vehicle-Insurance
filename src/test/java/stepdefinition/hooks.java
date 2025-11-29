package stepdefinition;

import org.testng.annotations.Test;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import pageObject.homePage;

import org.testng.annotations.BeforeTest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;

public class hooks {
	public static WebDriver driver;
	public static WebDriverWait wait;

  @Before
  public void beforeTest() {
	  Map<String, Object> prefs = new HashMap<String, Object>();
	  prefs.put("profile.managed_default_content_settings.images", 2);
	  EdgeOptions edgeoptions=new EdgeOptions();
	  edgeoptions.setExperimentalOption("prefs", prefs);
	  
	  	driver=new EdgeDriver(edgeoptions);
		driver.get("https://sampleapp.tricentis.com/101/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		wait=new  WebDriverWait(driver,Duration.ofSeconds(50));
		
  }
  @Before("@vehicledata")
  public void beforeVehicledataTest() {
	  homePage hp=new homePage(hooks.driver);
		hp.clickMotorcycle();
  }
  @Before("@insurancedata")
  public void beforeInsurancedataTest() {
	  homePage hp=new homePage(hooks.driver);
		hp.clickMotorcycle();
		driver.findElement(By.xpath("//*[@id=\"enterinsurantdata\"]")).click();
  }
  @Before("@productdata")
  public void beforeProductdataTest() {
	  homePage hp=new homePage(hooks.driver);
		hp.clickMotorcycle();
		driver.findElement(By.xpath("//*[@id=\"enterproductdata\"]")).click();
  }
  @Before("@priceoption")
  public void beforePriceoptionTest() {
	  homePage hp=new homePage(hooks.driver);
		hp.clickMotorcycle();
  }
  @Before("@sendquote")
  public void beforeSendquoteTest() {
	  homePage hp=new homePage(hooks.driver);
		hp.clickMotorcycle();
  }

  @After
  public void afterTest() {
	  driver.quit();
	  
  }

}
