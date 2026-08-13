package com.demowebshop.generic_utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class WebDriverUtility {
	WebDriver driver;
	public WebDriverUtility(WebDriver driver){
		this.driver=driver;

	}
	//Maximize 
	//Implicit wait
	//navigating
	//quite
	public void maximizeBrowserWindow() {
		driver.manage().window().maximize();
	}
	public void WaitForElements(int i) throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(i));
	}
     public void navigateToApplication(String string) {
    	 driver.get("https://demowebshop.tricentis.com/");
     }
     public void quitTheApplication() {
    	 driver.quit();
     }
	
}
