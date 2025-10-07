package com.comcast.crm.basetest;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.databaseutility.databaseutility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.loginpage;

public class BaseClass {
	
 public databaseutility dlib=new databaseutility();
 public FileUtility flib=new FileUtility();
 public ExcelUtility elib=new ExcelUtility();
 public JavaUtility  jlib=new JavaUtility();
 public WebDriverUtility wlib=new WebDriverUtility();
 
 public WebDriver driver=null;
 public static WebDriver sdriver=null;
 public ExtentSparkReporter spark;
 public ExtentReports report;
 
	@BeforeSuite(groups={"smokeTest" ,"regressionTest"})
	public void configBS() {
		System.out.println("===connect to DB,Report cconfig==");
		dlib.getDbconnection();
	
	//spark report config
	ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport.Report.html");
	spark.config().setDocumentTitle("CRM testSuite Results");
	spark.config().setReportName("CRM Report");
	spark.config().setTheme(Theme.DARK);
	// add Env information and create test
	ExtentReports report=new ExtentReports();
	report.attachReporter(spark);
	report.setSystemInfo("OS", "Windows-11");
	
	report.setSystemInfo("BROWSER", "CHROME-100");

	}
	@BeforeClass(groups={"smokeTest" ,"regressionTest"})
	public void configBC()throws Throwable {
		System.out.println("Lauch the browser");
		String BROWSER=flib.getDataFromPropertiesFile("browser");
			
		if(BROWSER.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}else if(BROWSER.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			}else {
				driver=new ChromeDriver();
			}
		sdriver=driver;
		UtilityClassObject.setDriver(driver);
	}
	
	@BeforeMethod(groups={"smokeTest" ,"regressionTest"})
	public void configBM() throws Throwable {
		System.out.println("login");
		String URL=flib.getDataFromPropertiesFile("url");
		String USERNAME=flib.getDataFromPropertiesFile("user");
		String PASSWORD=flib.getDataFromPropertiesFile("password");
		loginpage lp = new loginpage(driver);
		lp.logintoapp(URL, USERNAME, PASSWORD);
		
	}
	@AfterMethod(groups={"smokeTest" ,"regressionTest"})
	public void configAM() {
		System.out.println("logout");
		//HomePage hp=new HomePage(driver);
		//hp.logout();
		
	}
	
 
 @AfterClass(groups={"smokeTest" ,"regressionTest"})
	public void configAC() {
		System.out.println("close the browser");
	}
 @AfterSuite(groups={"smokeTest" ,"regressionTest"})
	public void configAs() throws SQLException {
		System.out.println("close Db,report backup====");
		dlib.closeDbconnection();
		
		report.flush();
		
		
		
		
		
		
	}


}
