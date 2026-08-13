package com.demowebshop.generic_utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class propertyUtilityclass {
	//Read data from properties file
	public String readDatafromPropertyFileUsingKeys(String key) throws FileNotFoundException, IOException {
		Properties property = new Properties();
		property.load(new FileInputStream("./src/test/resources/CommonTestData/login.properties"));
		 String data =property.getProperty(key);
		return property.getProperty(key);
	}

}
