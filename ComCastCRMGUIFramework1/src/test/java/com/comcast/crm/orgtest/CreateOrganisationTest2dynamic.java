package com.comcast.crm.orgtest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganisationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganisationsPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.loginpage;

public class CreateOrganisationTest2dynamic {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		FileUtility flib=new FileUtility();
		ExcelUtility elib=new ExcelUtility ();
		JavaUtility jlib=new JavaUtility();
		WebDriverUtility wlib=new WebDriverUtility();
		String BROWSER=flib.getDataFromPropertiesFile("browser");
		String URL=flib.getDataFromPropertiesFile("url");
		String USERNAME=flib.getDataFromPropertiesFile("user");
		String PASSWORD=flib.getDataFromPropertiesFile("password");
		 WebDriver driver=null;
		
		String OrgName=elib.getStringDtaFromExcel("org",10,2).toString()+ jlib.getRandomNumber();
		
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
		loginpage lp=new loginpage(driver);
		lp.logintoapp("admin","admin", "");
		
		//step:2 navigate to organization module
		HomePage hp=new HomePage(driver);
		hp.getOrglink().click();
		
		//step:3 create organization
		OrganisationsPage cop=new OrganisationsPage(driver);
		cop.getCreateneworgbtn().click();
		
		//step:4 enter all the details and create new organization
		
		  CreatingNewOrganisationPage cnop=new CreatingNewOrganisationPage(driver);
		    cnop.createOrg(OrgName);
		
		//verify header message expected result
		    OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		    Thread.sleep(4000);
		String actOrgName   = oip.getHeaderMsg().getText();
		
		if(actOrgName.contains(OrgName)) {
			System.out.println(OrgName+" information is created==PASS");
		}else {
			System.out.println(OrgName+" information is not created==FAIL");
			driver.close();
			
		}
		
		//go back to organizations page
		hp.getOrglink().click();
	//search for organization
	
				cop.getSearchedt().sendKeys(OrgName);
				wlib.select(cop.getSearchfedt(),"Organization Name");
			    cop.getSubmitedt().click();
			    
			   // In dynamic webtable select and delete Org
			    driver.findElement(By.xpath("//a[text()='"+OrgName+"']")).click();
			    
		}
		
		
		

	}


