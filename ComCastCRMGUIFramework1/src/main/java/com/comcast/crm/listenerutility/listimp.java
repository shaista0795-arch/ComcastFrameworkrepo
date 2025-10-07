  
package com.comcast.crm.listenerutility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
 public class listimp  implements ITestListener,ISuiteListener{
public ExtentReports report;
ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport.Report.html");
		spark.config().setDocumentTitle("CRM testSuite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		//add Env information
		 report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-11");
		
		report.setSystemInfo("BROWSER", "CHROME-100");

	}

	

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("Report backUP");
report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("======>"+result.getMethod().getMethodName()+">====START=====");
              test=report.createTest(result.getMethod().getMethodName());
              UtilityClassObject.setTest(test);
              test.log(Status.INFO,result.getMethod().getMethodName()+">====STARTED=====");

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("======>"+result.getMethod().getMethodName()+">====END=====");

		test.log(Status.PASS,result.getMethod().getMethodName()+">====COMPKLETED=====");

		
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
	String testNAme	=result.getMethod().getMethodName();
	String time=new Date().toString().replace(" ", "_").replace("_", " ");
	TakesScreenshot ts=(TakesScreenshot) BaseClass.sdriver;
	 String filePath=ts.getScreenshotAs(OutputType.BASE64);
	test.addScreenCaptureFromBase64String(filePath, testNAme+"_"+time);
	test.log(Status.FAIL,result.getMethod().getMethodName()+">====FAILED=====");

	

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP,result.getMethod().getMethodName()+">===SKIPPED=====");


	}



	}


                                                                                                                                       