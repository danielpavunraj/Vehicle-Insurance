package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import stepdefinition.hooks;

public class sentquotePage extends homePage{

	public sentquotePage(WebDriver driver) {
		super(driver);
	}
	
	public static void enterEmail(String email) {
		hooks.driver.findElement(By.id("email")).sendKeys(email);
	}
	public static void enterPhonenumber(String phone) {
		hooks.driver.findElement(By.id("phone")).sendKeys(phone);
	}
	public static void enterUsername(String username) {
		hooks.driver.findElement(By.id("username")).sendKeys(username);
	}
	public static void enterPassword(String password) {
		hooks.driver.findElement(By.id("password")).sendKeys(password);
	}
	public static void enterConfirmpassword(String confirmpassword) {
		hooks.driver.findElement(By.id("confirmpassword")).sendKeys(confirmpassword);
	}
	public static void clickSend() {
		hooks.driver.findElement(By.id("sendemail")).click();
	}


}
