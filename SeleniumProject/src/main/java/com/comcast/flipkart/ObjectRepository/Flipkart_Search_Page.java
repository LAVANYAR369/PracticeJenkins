package com.comcast.flipkart.ObjectRepository;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Flipkart_Search_Page {

    private WebDriver driver;

    // Close login popup
    @FindBy(xpath = "//button[text()='✕']")
    private WebElement closeLoginPopup;

    // Search box
    @FindBy(xpath = "//input[@name='q']")
    private WebElement searchBox;

    // Constructor
    public Flipkart_Search_Page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Business logic: close popup
    public void closeLoginPopup() {
        closeLoginPopup.click();
    }

    // Business logic: search product
    public void searchProduct(String productName) {
        searchBox.sendKeys(productName, Keys.ENTER);
    }
}
