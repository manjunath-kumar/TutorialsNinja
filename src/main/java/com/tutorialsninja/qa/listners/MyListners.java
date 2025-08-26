package com.tutorialsninja.qa.listners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tutorialsninja.qa.utils.ExtentReport;
import com.tutorialsninja.qa.utils.Utilities;

public class MyListners implements ITestListener {

	ExtentReports extentReport;
	ExtentTest extentTest;
//	String testName;
	
	@Override
	public void onStart(ITestContext context) {
		extentReport = ExtentReport.generateExtentReport();
		//System.out.prinExtentReportstln("Execution of Project started.");
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		//testName = result.getName();
		extentTest = extentReport.createTest(result.getName());
		extentTest.log(Status.INFO, result.getName()+" has started executing.");
		//System.out.println(testName+" has started executing.");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		//extentTest = extentReport.createTest(testName);
		extentTest.log(Status.PASS,result.getName()+" got succesfully executed.");
		//System.out.println(testName+" got succesfully executed.");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		WebDriver driver = null;
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
		} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String destinationScreenshotPath = Utilities.captureScreenshot(driver, result.getName());
		
		extentTest.addScreenCaptureFromPath(destinationScreenshotPath);
		extentTest.log(Status.INFO, result.getThrowable());
		extentTest.log(Status.FAIL, result.getName()+" got failed.");
		/*System.out.println(testName+" got failed.");
		System.out.println(result.getThrowable());
		System.out.println("Screen shot taken");*/
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		extentTest.log(Status.INFO, result.getThrowable());
		extentTest.log(Status.SKIP,result.getName()+" got skipped");
		/*
		 * System.out.println(testName+" got Skipped.");
		 * System.out.println(result.getThrowable());
		 */
	}

	@Override
	public void onFinish(ITestContext context) {
			extentReport.flush();
			
			String pathOfExtentReport = System.getProperty("user.dir") + "\\test-output\\ExtentReport\\extentReport.html";
			File extentReportPath = new File(pathOfExtentReport);
			try {
				Desktop.getDesktop().browse(extentReportPath.toURI());
			} catch (IOException e) {
				e.printStackTrace();
			}
			
	}
	
}
