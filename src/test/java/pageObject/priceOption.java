package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import stepdefinition.hooks;

public class priceOption extends homePage{
	public static WebElement price;

	public priceOption(WebDriver driver) {
		super(driver);
	}
	public static void selectPrice() {
		price=hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"priceTable\"]/tfoot/tr/th[2]/label[3]/span")));
		price.click();
	}
	
}
