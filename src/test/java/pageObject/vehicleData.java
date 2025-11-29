package pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import stepdefinition.hooks;

public class vehicleData extends homePage{
	public static WebDriver driver;
	
	public vehicleData(WebDriver driver) {
		super(driver);
	}
	public static void selectMake() {
		Select make=new Select(hooks.driver.findElement(By.id("make")));
		make.selectByIndex(5); 
	}
	public static void selectModel() {
		Select model=new Select(hooks.driver.findElement(By.id("model")));
		model.selectByIndex(2);
		
	}
	public static void enterCylindercapacity(String capacity) {
		hooks.driver.findElement(By.id("cylindercapacity")).sendKeys(capacity);
	}
	public static void enterEngineperformance(int num) {
		String performance=num+"";
		hooks.driver.findElement(By.id("engineperformance")).sendKeys(performance);

	}
	public static void selectDateofmanufacture() {
		hooks.driver.findElement(By.xpath("//*[@id=\"opendateofmanufacturecalender\"]/i")).click();
		String cyear=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]")).getText();
		String cmonth=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]")).getText();
		 while(!(cyear.equals("2003") && cmonth.equals("December")))
         {
			 hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[1]")).click();
			 cyear=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]")).getText();
			 cmonth=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]")).getText();
         }
		 hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[1]/td[3]/a")).click();
           
	}
	public static void selectNumberofseat() {
		Select seat=new Select(hooks.driver.findElement(By.id("numberofseatsmotorcycle")));
		seat.selectByIndex(2); 
	}
	public static void enterListprice(String price) {
		hooks.driver.findElement(By.id("listprice")).sendKeys(price);
	}
	public static void enterAnnualmileage(String mileage) {
		hooks.driver.findElement(By.id("annualmileage")).sendKeys(mileage);
	}
	public static void clickVNext() {
		hooks.driver.findElement(By.id("nextenterinsurantdata")).click();
	}
}
