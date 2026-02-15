package com.util;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CommonUtils {
	
	public static void takePicture(String path) throws IOException {
		WebDriver driver = DriverUtil.getDriver();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File sourcePicture = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File(path);
		FileUtils.copyFile(sourcePicture, destination);
		
	}

}
