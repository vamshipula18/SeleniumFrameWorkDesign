package Vamshipula_01.Tests.Resources;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {
	
	public static ExtentReports getReportObject()
	{
		//String path = System.getProperty("user.dir")+"//reports//index.html";
		String path = System.getProperty("user.dir") + File.separator + "reports" + File.separator + "ExtentReport.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		reporter.config().setReportName("WebAutomationresults");
		reporter.config().setDocumentTitle("TestResults");
		extent.setSystemInfo("Tester", "Vamshi Pula");
		extent.createTest(path);
		return extent;
				
	}

}
