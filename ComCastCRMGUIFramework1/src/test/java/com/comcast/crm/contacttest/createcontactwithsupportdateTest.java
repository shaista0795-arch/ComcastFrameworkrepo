package com.comcast.crm.contacttest;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.contactspage;
import com.comcast.crm.objectrepositoryutility.createnewcontactpage;

public class createcontactwithsupportdateTest  extends BaseClass{
	@Test(groups="regressionTest")
	public void createcontactwithsupportdate() throws Throwable {
	
		
		
		
		//read  testScript data from excel

		String LastName=elib.getStringDtaFromExcel("contact",4,2)+ jlib.getRandomNumber();
		
		System.out.println(LastName);

		
		
		//step:2 navigate to contact module
           HomePage hp=new HomePage(driver);
           hp.getContactlink().click();
           
		//step:3 create contact
           
		contactspage cp=new contactspage(driver);
           cp.getCreatenewcontactbtn().click();
           
		//step:4 enter all the details and create new contact
           
		String startDate=jlib.getSystemDateYYYYDDMM();
		String endDate=jlib.getRequiredDateYYYYDDMM(30);
		
		createnewcontactpage ccp=new createnewcontactpage (driver);
		ccp.createContactWithSupportDate(LastName,startDate,endDate);
		
		
		
		//verify header orgName info Expected Result
		
		String actStartDate=driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if(actStartDate.equals(startDate)) {
			System.out.println(startDate+" information is created==PASS");
		}else {
			System.out.println(startDate+" information is not created==FAIL");
			
		}
		String actendDate=driver.findElement(By.id("dtlview_Support End Date")).getText();
		if(actendDate.equals(endDate)) {
			System.out.println(endDate+" information is created==PASS");
		}else {
			System.out.println(endDate+" is not created==FAIL");
			
		}
		
		driver.close();
			
			
		}

	}


