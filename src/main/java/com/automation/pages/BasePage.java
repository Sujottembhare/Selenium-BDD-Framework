package com.automation.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import org.openqa.selenium.By;
public class BasePage {

	protected WebDriver driver;
	protected WebDriverWait wait;

	public BasePage(WebDriver driver) {
		this.driver= driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	public void click(By locator) {
	 waitForElementClickable(locator);
	driver.findElement(locator).click();
	}
	
	public void waitForElementVisible(By locator) {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void waitForElementClickable(By locator) {
	    wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public String getText(By locator) {
	    waitForElementVisible(locator);
	    return driver.findElement(locator).getText();
	}
	
	public void handleDropdownSelectByVisibleText(By locator, String text) {
	    waitForElementVisible(locator);
	    Select dropdown = new Select(driver.findElement(locator));
	    dropdown.selectByVisibleText(text);
	}
	
}
