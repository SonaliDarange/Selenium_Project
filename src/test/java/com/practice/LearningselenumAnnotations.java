package com.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demowebshop.generic_utility.WebDriverUtility;

public class LearningselenumAnnotations {

    private WebDriver driver;

    // Constructor
    public LearningselenumAnnotations(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "small-searchterms")
    WebElement searchTextfield;

    @FindBy(css = "[value='Search']")
    WebElement searchButton;

    // Business Logic
    void searchForProduct(String productName) {
        searchTextfield.sendKeys(productName);
        searchButton.click();
    }

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        WebDriverUtility wu = new WebDriverUtility(driver);

        wu.maximizeBrowserWindow();
        wu.WaitForElements(15);

        wu.navigateToApplication("https://demowebshop.tricentis.com/");

        LearningselenumAnnotations ls = new LearningselenumAnnotations(driver);

        ls.searchForProduct("mobile");

        driver.quit();
    }
}