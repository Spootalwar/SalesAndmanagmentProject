package com.SAI.listnerImplimentation;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.salesandinventory.baseutility.Baseclass;



public class ListenerImplimentaion implements ITestListener,ISuiteListener{
	
	public ExtentReports report;
	public static ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		Reporter.log(suite.getName()+"-----Report Configuration started---");
		System.out.println("onStart(ISuite suite)");
		String timeString=new Date().toString().replace(" ", "_").replace(":", "_");
		//spark report configuration 
		ExtentSparkReporter spark= new ExtentSparkReporter("./AdvanceReport/Report"+timeString+".html");//setting path of screen shot
		spark.config().setDocumentTitle("CRM Application");//provide title for document
		spark.config().setReportName("CRM Report");//provide name for the report
		spark.config().setTheme(Theme.DARK);//provide theme (Background)
		
		//add environment Information and create Test
		report=new ExtentReports();
		report.attachReporter(spark);// pass reference of config to get info of report
		report.setSystemInfo("OS", "Windows-11");
		
		
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
		System.out.println("onFinish(ISuite suite)");
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testName=result.getMethod().getMethodName();
		test=report.createTest(testName);
		//UtilityClassObject.settest(test);
		test.log(Status.INFO, testName+"==Started==");
		System.out.println("onTestStart(ITestResult result)");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName= result.getMethod().getMethodName();
		test.log(Status.PASS,testName+"Succesfully completed");
		System.out.println("onTestSuccess(ITestResult result)");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName= result.getMethod().getMethodName();
		String timeStamp =new Date().toString().replace(" ", "_").replace(":", "_");
		TakesScreenshot ts=(TakesScreenshot)Baseclass.sdriver; 
		//TakesScreenshot ts=(TakesScreenshot)UtilityClassObject.getDriver();
		String screenshot = ts.getScreenshotAs(OutputType.BASE64);
		
		test.addScreenCaptureFromBase64String(screenshot,testName+"_"+timeStamp);
		test.log(Status.FAIL, testName+"==Failed==");
		System.out.println("onTestFailure(ITestResult result)");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String testName= result.getMethod().getMethodName();
		test.log(Status.SKIP, testName+"==Skipped==");
		System.out.println("onTestSkipped(ITestResult result)");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart(ITestContext context)");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onFinish(ITestContext context)");
	}
	

}
