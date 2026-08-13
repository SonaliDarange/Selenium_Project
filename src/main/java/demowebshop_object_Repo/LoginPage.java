package demowebshop_object_Repo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver,this);
	}
     @FindBy(id="Email")
   private  WebElement emailTextfield;
     @FindBy(id="Password")
     private WebElement passwordTextfield;
     @FindBy(css="[value='Log in']")
     private WebElement LoginButton;
	public WebElement getEmailTextfield() {
		return emailTextfield;
	}
	public WebElement getPasswordTextfield() {
		return passwordTextfield;
	}
	public WebElement getLogin() {
		return LoginButton;
	}
     //Login as user
	public void loginAsValidUser(String validEmail,String validPassword) {
		emailTextfield.sendKeys(validEmail);
		passwordTextfield.sendKeys(validPassword);
		LoginButton.click();
	}
     
}
