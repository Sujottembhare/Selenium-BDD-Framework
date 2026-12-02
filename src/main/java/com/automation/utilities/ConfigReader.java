package com.automation.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader  {

	private Properties properties=new Properties();
	
	public ConfigReader() throws IOException{
		FileInputStream fis=new FileInputStream("src/test/resources/config.properties");
		properties.load(fis);
	}
	
	public String getProperty(String key) {
		return properties.getProperty(key);
	}
	
}
