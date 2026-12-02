package com.automation.driver;
import com.automation.utilities.Log;
import com.automation.utilities.ConfigReader;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//check update after merging code on github
public class DriverFactory {
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	 
	public static void initDriver() throws IOException {

	    ConfigReader config = new ConfigReader();

	    String browser = config.getProperty("browser");

	    if (browser.equalsIgnoreCase("chrome")) {
	        driver.set(new ChromeDriver());
	    }

	    driver.get().manage().window().maximize();

	    Log.info(browser + " browser launched successfully");
	}
	 
	 public static WebDriver getDriver() {
		    return driver.get();
		}
	 
	 public static void quitDriver() {
		 if(driver != null)  // If a browser driver exists, close it. Otherwise, do nothing
		 {
			 driver.get().quit();
			 Log.info("Browser closed successfully");
			 driver.remove();  // Remove the driver from ThreadLocal to avoid memory leaks
		 }
	 }
	 
}
