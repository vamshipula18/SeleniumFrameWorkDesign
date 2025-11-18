package Vamshipula_01.Tests.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Vamshipula_01.Tests.Resources.ExtentReportNG;

public class Listeners extends BaseTest implements ITestListener {
	
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	ExtentReports extent = ExtentReportNG.getReportObject(); //Static Object
	ExtentTest test;

	 @Override
	    public void onTestStart(ITestResult result) {
	        test = extent.createTest(result.getMethod().getMethodName());
	        extentTest.set(test);;
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        extentTest.get().log(Status.PASS, "Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	    	extentTest.get().fail(result.getThrowable());
	    	try {
	    		driver = (WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
	    	}catch(Exception e1) {
	    		e1.printStackTrace();
	    	}
	    	String filePath = null;
	    	try {
	    		filePath = getScreenShot(result.getMethod().getMethodName(),driver);
	    		
	    	}catch(IOException e) {
	    		e.printStackTrace();
	    	}
	    	extentTest.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
	        }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	    	extentTest.get().log(Status.SKIP, "Test Skipped");
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush(); // Write the report to disk
	    }

	}
