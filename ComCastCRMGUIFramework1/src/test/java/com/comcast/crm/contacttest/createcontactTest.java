package com.comcast.crm.contacttest;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.contactspage;
import com.comcast.crm.objectrepositoryutility.createnewcontactpage;
/**
 * 
 * @author shaista
 */
@Test(groups="smokeTest")

public class createcontactTest extends BaseClass{
public  void createcontact() throws Throwable {
		// TODO Auto-generated method stub
		
				
		//read  testScript data from excel
		
		String LastName=elib.getStringDtaFromExcel("contact",1,2)+jlib.getRandomNumber();
		System.out.println(LastName);
		
	   /*step:2 navigate to contact module*/
		
		HomePage hp=new HomePage(driver);
		Thread.sleep(5);
		hp.getContactlink().click();
		
		
		//create contact
		contactspage cp=new contactspage(driver);
        cp.getCreatenewcontactbtn().click();
        
		//s 
     //   step:4 enter all the details and create new contact
        
		createnewcontactpage ccp= new createnewcontactpage(driver);

		ccp.createContact(LastName);
		
		
		
		String actHeader=cp.getHeadermsg().getText();
		boolean status=actHeader.contains(LastName);
		
		Assert.assertEquals(status, true);	
	
		
		
		//verify header orgName info Expected Result
		String actLastName=cp.getLastname().getText();
		SoftAssert soft =new SoftAssert();
		soft.assertEquals(actLastName, LastName);
		
			
}			
		
}