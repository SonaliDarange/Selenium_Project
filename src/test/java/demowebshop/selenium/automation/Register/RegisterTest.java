package demowebshop.selenium.automation.Register;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.collections4.functors.IfClosure;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import demowebshop_object_Repo.RegisterPage;
import demowebshop_object_Repo.WelecomePage;


public class RegisterTest {


	public static void main(String[] args) throws FileNotFoundException, IOException {
			//Reading Common Data from Properties file
			Properties property = new Properties();
			property.load(new FileInputStream("./src/test/resources/CommonTestData/login.properties"));
			String browser = property.getProperty("Browser");
			String applicationUrl = property.getProperty("URL");
			
			//Reading test specific data from excel file
			String filePath = "./src/test/resources/TestScriptData/Testdata2.xlsx";
			FileInputStream fis = new FileInputStream(filePath);
					Workbook  wb = WorkbookFactory.create(fis);
					Sheet sh = wb.getSheet("Register");
					DataFormatter format = new DataFormatter();
					String FirstName = format.formatCellValue(sh.getRow(1).getCell(1)); 
					String LastName = format.formatCellValue(sh.getRow(1).getCell(2)); 
					String gender = format.formatCellValue(sh.getRow(1).getCell(3)); 
					String email = format.formatCellValue(sh.getRow(1).getCell(4)); 
					String password = format.formatCellValue(sh.getRow(1).getCell(5)); 
					wb.close();

			
			//Launching the browser
			WebDriver driver = null;
			if (browser.contains("chrome")) {
				driver = new ChromeDriver();	
			} else if (browser.contains("edge")) {
				driver = new EdgeDriver();
			}
			else if (browser.contains("firefox")) {
				driver = new FirefoxDriver();
			
				}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			//Navigate to DemowebShop
//			driver.get(applicationUrl);
//			driver.findElement(By.linkText("Register")).click();
//			if (gender.contains("male")) {
//				driver.findElement(By.id("gender-male")).click();
//			}
//			else {
//				driver.findElement(By.id("gender-female")).click();
//			}
//			driver.findElement(By.id("FirstName")).sendKeys(FirstName);
//			driver.findElement(By.id("LastName")).sendKeys(LastName);
//			driver.findElement(By.id("Email")).sendKeys(email);
//			driver.findElement(By.id("Password")).sendKeys(password);
//			driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
//			driver.findElement(By.id("register-button")).click();
//			
			WelecomePage wp=new WelecomePage(driver);
			RegisterPage RP=new RegisterPage(driver);
			wp.clickOnRegisterLink();
			RP.RegisterAsValidUser(email,password);
			
			//Validate
			String successMessage = driver.findElement(By.xpath("//div[contains(text(),'Your registration completed')]")).getText();
			if (successMessage.contains("registration completed")) {
				System.out.println("Test Case : Pass");
			}
			else {
				System.out.println("Test Case : Pass");
			}
			driver.quit();
		}
	
	}


