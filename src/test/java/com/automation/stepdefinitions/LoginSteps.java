package com.automation.stepdefinitions;
import com.automation.utilities.ExcelReader;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.automation.driver.DriverFactory;
import com.automation.pages.LoginPage;

public class LoginSteps {
	
private LoginPage loginPage;

ExcelReader excelReader = new ExcelReader();


	@Given("user is on login page")
		public void user_is_on_login_page() throws IOException {
			 WebDriver driver = DriverFactory.getDriver();
			    loginPage = new LoginPage(driver);
			    loginPage.openLoginPage();
			    
		}
	
	
	@When("user enters valid username and password")
		public void user_enters_valid_username_and_password() throws Exception {
//		loginPage.enterUserName("standard_user");
//		loginPage.enterPassword("secret_sauce");
		String username=excelReader.readExcelData("src/test/resources/testdata.xlsx","sheet1", 1, 0);
		String password=excelReader.readExcelData("src/test/resources/testdata.xlsx","sheet1", 1, 1);
		loginPage.enterUserName(username);
		loginPage.enterPassword(password);
		
		}
	
	
	@When("user click on submit button")
		public void user_click_on_submit_button() {
			loginPage.clickSubmitButton();
		}
	
	
	@Then("user should see the homepage")
		public void user_should_see_the_homepage() {
			String url = DriverFactory.getDriver().getCurrentUrl();
			Assert.assertEquals(url, "https://www.saucedemo.com/inventory.html");
		}
	
	@When("user enters invalid {string} and {string} credentials")
	public void user_enters_invalid_credentials(String username, String password) {
		loginPage.enterUserName(username);
		loginPage.enterPassword(password);
		loginPage.clickSubmitButton();		
	} 	
	
	@Then("user should see an error message")
	public void user_should_see_an_error_message() {
		String errorMessage = loginPage.getErrorMessage();
		Assert.assertEquals(errorMessage, "Epic sadface: Username and password do not match any user in this service");
	}
}
