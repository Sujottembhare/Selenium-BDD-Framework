package com.automation.utilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

	public static void takeScreenshot(WebDriver driver) throws IOException {

		  File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		  
		  String fileName = "screenshot_" + System.currentTimeMillis() + ".png";   // Generate a unique filename based on the current timestamp
	        File destination = new File("screenshots/" + fileName); // Specify the destination folder and filename for the screenshot

	        FileUtils.copyFile(source, destination);
	       

	}
}
