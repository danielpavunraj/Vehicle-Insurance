package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import stepdefinition.hooks;

public class productData extends homePage{
	

	public productData(WebDriver driver) {
		super(driver);
	}
	public static void selectStartdate() {
		hooks.driver.findElement(By.xpath("//*[@id=\"openstartdatecalender\"]/i")).click();
		String cyear=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]")).getText();
		String cmonth=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]")).getText();
		while(!(cyear.equals("2026") && cmonth.equals("May"))) {
			hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]")).click();
			cyear=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[2]")).getText();
			cmonth=hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div/span[1]")).getText();
		}
		hooks.driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[1]/td[6]/a")).click();
	}
	public static void selectInsurancesum() {
		Select insurancesum=new Select(hooks.driver.findElement(By.id("insurancesum")));
		insurancesum.selectByIndex(2);
	}
	public static void selectDamageinsurance() {
		Select damageinsurance=new Select(hooks.driver.findElement(By.id("damageinsurance")));
		damageinsurance.selectByIndex(1);
	}
	public static void selectOptionalproduct() {
		hooks.driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[3]/div[4]/p/label[1]/span")).click();
	}
	public static void clickPNext() {
		hooks.driver.findElement(By.id("nextselectpriceoption")).click();
		
	}

}
