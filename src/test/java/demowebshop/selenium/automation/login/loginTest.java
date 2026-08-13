package demowebshop.selenium.automation.login;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.demowebshop.generic_utility.WebDriverUtility;

public class loginTest {

		public static void main(String[] args) throws IOException {
			//Read data from properties File
			//File file = new File("./src/test/resources/CommonTestData/Login.properties");
			//FileInputStream fis = new FileInputStream("./src/test/resources/CommonTestData/Login.properties");
		//	PropertieUtility pu=new PropertiesUtility();
			String browser =pu.readDatafromPropertyfileUsingKey("Browser");
			String url =pu.readDatafromPropertyfileUsingKey("url");
			String Email =pu.readDatafromPropertyfileUsingKey("Browser");
			String Password =pu.readDatafromPropertyfileUsingKey("Browser");
			
			String browser1 = property.getProperty("Browser");
			String url = property.getProperty("URL");
			String email = property.getProperty("validEmail");
			String password = property.getProperty("validPassword");
			
			//verify user is able to login
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			WebDriverUtility wu=new WebDriverUtility(driver);
			 wu.maximizeBrowserWindow();
			 wu.WaitForElements(15);
			//navigating to demowebshop
			
			driver.get(url);
			//clicking on login link
			driver.findElement(By.linkText("Log in")).click();
			//Enter valid Email
			driver.findElement(By.id("Email")).sendKeys(email);
			//Enter valid password
			driver.findElement(By.id("Password")).sendKeys(password);
			//Click on login button
			driver.findElement(By.cssSelector("[value='Log in']")).click();
			//verify
			String accountId = driver.findElement(By.linkText("sonalidarange20@gmail.com")).getText();
			if (accountId.equals("sonalidarange20@gmail.com")) {
				System.out.println("Test Case : Pass");
				
			}
			else
				System.out.println("Test Case : Fail");
			driver.quit();

		}
	}
