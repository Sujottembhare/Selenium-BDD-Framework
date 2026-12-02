package com.automation.pages;
import org.openqa.selenium.WebDriver;

import com.automation.utilities.ConfigReader;
import com.automation.utilities.Log;

import java.io.IOException;

import org.openqa.selenium.By;
public class LoginPage extends BasePage {


	
	private By username = By.id("user-name");
	private By password = By.id("password");
	private By submitButton = By.id("login-button");
	
	
	public LoginPage(WebDriver driver)	{
		super(driver);	
	}
	
	public void enterUserName(String user) {
		driver.findElement(username).sendKeys(user);
	}
	
	public void enterPassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	
	public void clickSubmitButton() {
		driver.findElement(submitButton).click();
	}
	
	public void loginToApp(String user ,String pass) {
		enterUserName(user);
		enterPassword(pass);
		clickSubmitButton();		
	}
	
	public void openLoginPage() throws IOException {

	    ConfigReader config = new ConfigReader();

	    driver.get(config.getProperty("url"));
	}
	
	public String getErrorMessage() {
		return driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
	}

	
}