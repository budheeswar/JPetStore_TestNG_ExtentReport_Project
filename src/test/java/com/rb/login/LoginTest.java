package com.rb.login;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.rb.listeners.MyListener;
import com.rb.pages.LaunchPage;
import com.rb.pages.LoginPage;
import com.util.DriverUtil;
import com.util.PropertyLoader;

@Listeners(MyListener.class)
public class LoginTest {
  @Test
  public void loginToApplication() throws InterruptedException {
	  
	  WebDriver driver = DriverUtil.getDriver();
	  
	  LaunchPage lp= new LaunchPage(driver);
	  lp.clickEnterTheStore();
	  
	  LoginPage loginP= new LoginPage(driver);
	  loginP.elementClick("signin");
	  loginP.enterInput("username",PropertyLoader.getPropertyByName("username"));
	  loginP.enterInput("password","Test@123");
	  loginP.elementClick("login");
	  
	  boolean loginSuccessfull = loginP.verifyLogin();
	  Assert.assertTrue(loginSuccessfull);
	  
	  Thread.sleep(3000);
	  
	  DriverUtil.quitDriver();
	  
  }
  @Test
  public void loginWithInvalidCredentials() throws InterruptedException {
 WebDriver driver = DriverUtil.getDriver();
	  
	  LaunchPage lp= new LaunchPage(driver);
	  lp.clickEnterTheStore();
	  
	  LoginPage loginP= new LoginPage(driver);
	  loginP.elementClick("signin");
	  loginP.enterInput("username","Deva");
	  loginP.enterInput("password","Test@123");
	  loginP.elementClick("login");
	  
	  boolean loginSuccessfull = loginP.verifyInvalidLogin();
	  Assert.assertTrue(loginSuccessfull);
	  
	  Thread.sleep(3000);
	  
	  DriverUtil.quitDriver();
  }
}
