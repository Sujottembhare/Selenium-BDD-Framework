package com.automation.hooks;

import com.automation.driver.DriverFactory;
import java.io.IOException;
import com.automation.utilities.ScreenshotUtil;
import io.cucumber.java.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
	public void setUP() throws IOException {
	DriverFactory.initDriver();
	}
    
    
    @After
    public void tearDown(Scenario scenario) throws IOException {
    	
    	   if (scenario.isFailed()) {
    	        ScreenshotUtil.takeScreenshot(DriverFactory.getDriver());
    	    }
		DriverFactory.quitDriver();
	}
}
