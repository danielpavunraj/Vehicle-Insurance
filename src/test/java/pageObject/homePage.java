package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import stepdefinition.hooks;

public class homePage {
	WebDriver driver;
	
	public homePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public static void clickMotorcycle() {
		hooks.driver.findElement(By.id("nav_motorcycle")).click();
	}
	public static void clickPONext() {
		hooks.driver.findElement(By.id("nextsendquote")).click();
	}
}
