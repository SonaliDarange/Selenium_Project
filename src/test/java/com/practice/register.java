package com.practice;

import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class register {

	public static void main(String[] args)throws IOException{
		//Read data from properties file
		//file file=new File("./src/test/resurce/CommonTestData/login.properties")
		//fileInputStream fis=new FileInputStream("./src/test/resources/commonTestData/login.properties");
		Properties property=new Properties();
		property.load(new FileInputStream("./src/test/resource/CommonTestData/login.properties"));
		String browser=property.getProperty("Browser");
		String url=property.getProperty("URL");
		String Email=property.getProperty("validEmail");
		String Password=property.getProperty("Password");
		//verify user is able to login
		WebDriver driver=new chromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitylyWait(Duration.ofSeconds(15));
		//navigating to demowebshop 
		driver.get(url);
		d
		
	}

}
