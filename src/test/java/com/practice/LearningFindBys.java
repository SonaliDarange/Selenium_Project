package com.practice;

import org.openqa.selenium.support.FindBy;
	
	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.FindBys;
	import org.openqa.selenium.support.PageFactory;

	public class LearningFindBys {
	   
		@FindBys ({@FindBy(linkText = "Log in"), @FindBy(xpath = "//a[text()='Log in']") })
		WebElement loginClick;
		WebDriver driver;
		LearningFindBys(WebDriver driver){
			this.driver = driver;
			PageFactory.initElements(driver, this);	
		}
		public static void main(String[] args) {
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://demowebshop.tricentis.com/");
			LearningFindBys lf = new LearningFindBys(driver);
			lf.loginClick.click();
		}
		
	}

