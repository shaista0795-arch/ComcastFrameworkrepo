package com.comcast.crm.orgtest;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class CreateOrganisationWithPhoneno {

	public static void main(String[] args) throws Throwable {
		FileUtility flib=new FileUtility();
		ExcelUtility elib=new ExcelUtility ();
		JavaUtility jlib=new JavaUtility();
		String BROWSER=flib.getDataFromPropertiesFile("browser");
		String URL=flib.getDataFromPropertiesFile("url");
		String USERNAME=flib.getDataFromPropertiesFile("user");
		String PASSWORD=flib.getDataFromPropertiesFile("password");
		
	WebDriver driver=null;
		//generate the random number
				Random random=new Random();
		      int randomInt= random.nextInt(1000);
		//read  testScript data from excel
	
		String OrgName=elib.getStringDtaFromExcel("org",7,2)+jlib.getRandomNumber();
		String phoneNumber=elib.getStringDtaFromExcel("org",7,3);
		System.out.println(OrgName);
		

		if(BROWSER.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}else if(BROWSER.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			}else {
				driver=new ChromeDriver();
			}
		//step-1 login:
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();

		//step:2 navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();
		//step:3 create organization
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		//step:4 enter all the details and create new organization
		driver.findElement(By.name("accountname")).sendKeys(OrgName);
		
		 driver.findElement(By.id("phone")).sendKeys(phoneNumber);
		 
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		
		
		//verify the  phoneNumber
		String actPhoneNumber=driver.findElement(By.id("dtlview_Phone")).getText();
		if(actPhoneNumber.equals(phoneNumber)) {
			System.out.println(phoneNumber+" information is created==PASS");
		}else {
			System.out.println(phoneNumber+" information is not created==FAIL");
			
			
			
		}
		
		
		//logout
		Actions act=new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]")));
		driver.findElement(By.linkText("Sign Out")).click();


	}




	}


