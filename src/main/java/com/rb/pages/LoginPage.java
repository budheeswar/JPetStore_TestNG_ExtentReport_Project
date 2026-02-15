package com.rb.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	private LoginPage() {
		
	}
	
	@FindBy(xpath="//*[text()='Sign In']")
	WebElement signIn;
	
	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(name="signon")
	WebElement Login;
	
	@FindBy(xpath="//*[text()='My Account']")
	WebElement loginVerification;
	
	@FindBy(xpath="//*[@class='messages']/li")
	WebElement InvalidLoginVerification;
	
	
	public void elementClick(String elementName) {
		if(elementName.equalsIgnoreCase("login")) {
			Login.click();
		}
		if(elementName.equalsIgnoreCase("signin")) {
			signIn.click();
		}
		
	}
	public void enterInput(String elementName,String value) {
		if(elementName.equalsIgnoreCase("username")) {
			username.clear();
			username.sendKeys(value);
		}
		if(elementName.equalsIgnoreCase("password")) {
			password.clear();
			password.sendKeys("Test@123");
		}
		
	}
	public boolean verifyLogin() {
		boolean isSuccess = loginVerification.isDisplayed();
		return isSuccess;
	}
	public boolean verifyInvalidLogin() {
		boolean isFailed = InvalidLoginVerification.getText().contains("Invalid username");
		return isFailed;
	}
	
	

}
