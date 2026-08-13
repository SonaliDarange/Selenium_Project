package demowebshop_object_Repo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelecomePage {
	WebDriver driver;
	public WelecomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(linkText="Log in")
     private WebElement loginlink;
	
	@FindBy(linkText="Register")
	 private WebElement Registerlink;
	
	
	public WebElement getLoginlink() {
		return loginlink;
	}

	public WebElement getRegisterlink() {
		return Registerlink;
	}
	//business logic (click on login link)
	public void clickOnLoginLink() {
		loginlink.click();;
		
	}

	public void clickOnRegisterLink() {
		// TODO Auto-generated method stub
		Registerlink.click();
		
	}
}
