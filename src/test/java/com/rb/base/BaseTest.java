package com.rb.base;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.rb.listeners.MyListener;
import com.rb.pages.LaunchPage;
import com.util.DriverUtil;

@Listeners(MyListener.class)
public class BaseTest {
  @Test
  public void launchApp() {
	  
	  WebDriver driver = DriverUtil.getDriver();
	  
	  LaunchPage launchPage = new LaunchPage(driver);
	  launchPage.clickEnterTheStore();
	  
	  //validation
	  String ExpectedURL="https://petstore.octoperf.com/actions/Catalog.action";
	  String ActualURL=driver.getCurrentUrl();
	  System.out.println(ActualURL);
	  Assert.assertEquals(ActualURL, ExpectedURL);
	  
	  DriverUtil.quitDriver();
	  
	 
  }
}
