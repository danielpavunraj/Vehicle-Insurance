package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import stepdefinition.hooks;

public class insurantData extends homePage{
	WebDriver driver;
	
	public insurantData(WebDriver driver) {
		super(driver);
	}
	public static void enterFirstname(String fname) {
		hooks.driver.findElement(By.id("firstname")).sendKeys(fname);
	}
	public static void enterLastname(String lname) {
		hooks.driver.findElement(By.id("lastname")).sendKeys(lname);
	}
	public static void selectDOB() {
		hooks.driver.findElement(By.xpath("//*[@id=\"opendateofbirthcalender\"]/i")).click();
		String cyear=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]")).getText();
		String cmonth=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]")).getText();
		while(!(cyear.equals("2003")&&(cmonth.equals("December")))) {
			hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[1]")).click();
			cyear=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]")).getText();
			cmonth=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]")).getText();
		}
		hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[3]/td[4]/a")).click();
	}
	public static  void selectCountry() {
		Select country=new Select(hooks.driver.findElement(By.id("country")));
		country.selectByIndex(2);
	}
	public static void enterZipcode(String zipcode) {
		hooks.driver.findElement(By.id("zipcode")).sendKeys(zipcode);
	}
	public static void selectOccupation() {
		Select occupation=new Select(hooks.driver.findElement(By.id("occupation")));
		occupation.selectByIndex(2);
	}
	public static void selectHobby() {
		hooks.driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[2]/div[10]/p/label[4]/span")).click();
	}
	public static void clickINext() {
		hooks.driver.findElement(By.id("nextenterproductdata")).click();
	}
}
