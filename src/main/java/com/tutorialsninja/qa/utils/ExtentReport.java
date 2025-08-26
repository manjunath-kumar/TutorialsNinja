package com.tutorialsninja.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport {

		public static ExtentReports generateExtentReport() {
			
			ExtentReports extentReport = new ExtentReports();
			File extentReportFile = new File(System.getProperty("user.dir")+"\\test-output\\ExtentReport\\extentReport.html");
			ExtentSparkReporter sparkReport = new ExtentSparkReporter(extentReportFile);
			
			sparkReport.config().setTheme(Theme.DARK);
			sparkReport.config().setReportName("Tutorials ninja automation results Report");
			sparkReport.config().setDocumentTitle("TN Automation Report");
			sparkReport.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss");
			
			extentReport.attachReporter(sparkReport);
			
			Properties configProperties = new Properties();
			File configPropFile = new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\tutorialsninja\\qa\\config\\config.properties");
			FileInputStream fisConfigProp;
			try {
				fisConfigProp = new FileInputStream(configPropFile);
				configProperties.load(fisConfigProp);

			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			extentReport.setSystemInfo("Application URL", configProperties.getProperty("url"));
			extentReport.setSystemInfo("Browser Name", configProperties.getProperty("browserName"));
			extentReport.setSystemInfo("Email", configProperties.getProperty("validEmail"));
			extentReport.setSystemInfo("Password", configProperties.getProperty("validPassword"));
			extentReport.setSystemInfo("Operating System", System.getProperty("os.name"));
			extentReport.setSystemInfo("User name", System.getProperty("user.name"));
			extentReport.setSystemInfo("Java Version", System.getProperty("java.version"));
			
			return extentReport;
		}
} 
 