package demowebshop_object_Repo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		 PageFactory.initElements(driver,this);
	}
     @FindBy(id="Email")
   private  WebElement emailTextfield;
     @FindBy(id="Password")
     private WebElement passwordTextfield;
     @FindBy(css="[value='Register']")
     private WebElement RegisterButton;
	public WebElement getEmailTextfield() {
		return emailTextfield;
	}
	public WebElement getPasswordTextfield() {
		return passwordTextfield;
	}
	public WebElement getLogin() {
		return RegisterButton;
	}
     //Login as user
//	public void RegisterAsValidUser(String validEmail,String validPassword) {
//		emailTextfield.sendKeys(validEmail);
//		passwordTextfield.sendKeys(validPassword);
//		RegisterButton.click();
//	}
	public void RegisterAsValidUser(String email, String password) {
		// TODO Auto-generated method stub
		emailTextfield.sendKeys(email);
		passwordTextfield.sendKeys(password);
		RegisterButton.click();
	}
    

}
