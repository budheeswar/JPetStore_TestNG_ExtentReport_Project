package com.rb.extent;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
	public static ExtentReports extent;
	public static ExtentReports getInstance() {
		if(extent ==null) {
			//ExtentSparkReporter reporter = new ExtentSparkReporter("target/extentReports/ExtentReport.html");
			String reporterPath = System.getProperty("user.dir")+"/target/extentReports/";
			// if path not exist then create 
			File dir = new File(reporterPath);
			if(!dir.exists()) {
				dir.mkdirs();
			}
			
			ExtentSparkReporter reporter= new ExtentSparkReporter(reporterPath+"ExtentReport.html");
			reporter.config().setReportName("Deva Automation Report");
			reporter.config().setDocumentTitle("Test Automation Practice Document");
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			
			extent.setSystemInfo("Tester", "Deva");
			extent.setSystemInfo("Environment", "QA");
			
		}
		return extent;
	}

}
