package com.util;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverUtil {
private static WebDriver driver;
	
	private DriverUtil() {
		// 
	}
	
	public static WebDriver getDriver() {
		
		if(driver == null) {
			String browserName=PropertyLoader.getPropertyByName("browserName");
			if(browserName.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				
				
			}else if(browserName.equalsIgnoreCase("edge")){
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
			}else {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			}
			
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://petstore.octoperf.com/");
		}
		return driver;
		
	}
	public static void quitDriver() {
		if(driver!=null) {
			driver.quit();
			driver=null;
		}
	}

}
