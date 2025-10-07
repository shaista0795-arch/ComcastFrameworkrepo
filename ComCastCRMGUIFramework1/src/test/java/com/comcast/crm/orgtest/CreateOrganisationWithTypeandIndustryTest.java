package com.comcast.crm.orgtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class CreateOrganisationWithTypeandIndustryTest {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		WebDriver driver=null;
		FileUtility flib=new FileUtility();
		ExcelUtility elib=new ExcelUtility ();
		JavaUtility jlib=new JavaUtility();
		String BROWSER=flib.getDataFromPropertiesFile("browser");
		String URL=flib.getDataFromPropertiesFile("url");
		String USERNAME=flib.getDataFromPropertiesFile("user");
		String PASSWORD=flib.getDataFromPropertiesFile("password");
		//read  testScript data from excel
		
		String OrgName=elib.getStringDtaFromExcel("org",4,2)+ jlib.getRandomNumber();
		String industry=elib.getStringDtaFromExcel("org", 4,3).toString();
		String 	type=elib.getStringDtaFromExcel( "org",4,4);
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
		WebElement wbsele1=driver.findElement(By.name("industry"));
		 Select sel1=new Select(wbsele1);
		 sel1.selectByVisibleText(industry);
		 
		 
		 WebElement wbsele2=driver.findElement(By.name("accounttype"));
		 Select sel2=new Select(wbsele2);
		 sel2.selectByVisibleText(type);
		 
		 
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		
		//verify the  industry and type
		String actindustries=driver.findElement(By.id("dtlview_Industry")).getText();
		if(actindustries.equals(OrgName)) {
			System.out.println(industry+" information is created==PASS");
		}else {
			System.out.println(industry+" information is not created==FAIL");
			
			
			
		}
	
			
		String acttype=driver.findElement(By.id("dtlview_Type")).getText();
		if(actindustries.equals(OrgName)) {
			System.out.println(type+" information is created==PASS");
		}else {
			System.out.println(type+" information is not created==FAIL");
			
			
			
		}
		
		
		//logout
		Actions act=new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//img[@src=\"themes/softed/images/user.PNG\"]")));
		driver.findElement(By.linkText("Sign Out")).click();


	}

}
