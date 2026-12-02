package com.automation.stepdefinitions;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.automation.driver.DriverFactory;
import com.automation.pages.ProductPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import com.automation.pages.LoginPage;
public class ProductSteps {
	private ProductPage productPage;

	@Given("user is on the product page")
	public void user_is_on_the_product_page() throws IOException {
		LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
		loginPage.openLoginPage();
		loginPage.loginToApp("standard_user", "secret_sauce");

		 productPage = new ProductPage(DriverFactory.getDriver());
	}
	
	@When("user clicks on add to cart button")
	public void user_clicks_on_add_to_cart_button() {
		productPage.addBagpacktoCart();
	}
	
	@Then("backpack should be added to the cart")
		public void backpack_should_be_added_to_the_cart() {
		String actualCount = productPage.getCartBadgeCount();
		Assert.assertEquals(actualCount, "1", "Cart badge count is not as expected");
	}
	
}
