package org.simplify3x.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getReportObject() {
		String path = System.getProperty("user.dir") + "\\reports\\index.html";
		// expects a path where should be created - It's responsible for creating report
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");

		ExtentReports extent = new ExtentReports(); // drive all the reporting execution

		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Sushma");
		return extent;
	}

}
