package com.automation.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class ProductPage extends BasePage {

	private By addToCart = By.id("add-to-cart-sauce-labs-bike-light");
	private By cartBadge = By.className("shopping_cart_badge");
	
	public ProductPage(WebDriver driver) {
		super(driver);
	}
	
	public void addBagpacktoCart() {
		driver.findElement(addToCart).click();
	}
	
	public String getCartBadgeCount() {
	    return driver.findElement(cartBadge).getText();
	}
}
