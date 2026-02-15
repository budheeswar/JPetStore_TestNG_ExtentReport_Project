package com.rb.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LaunchPage {
	
	WebDriver driver;
	
	public LaunchPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	private LaunchPage() {
		// restricting
	}
	
	@FindBy(xpath="(//*[@id='Content']/p)[1]/a")
	WebElement enterTheStore;
	
	public void clickEnterTheStore() {
		enterTheStore.click();
	}
	
	
	
	
	
	

}
