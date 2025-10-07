package com.comcast.crm.contacttest;

import org.openqa.selenium.By;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganisationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganisationsPage;

public class CreateContactWithOrgTest extends BaseClass {

public void createconwithorg() throws Throwable {
		
		
	
		
		
		
		String OrgName=elib.getStringDtaFromExcel("contact",7,2)+jlib. getRandomNumber();
		String contactLastName=elib.getStringDtaFromExcel("contact",7,3).toString()+jlib .getRandomNumber();
		System.out.println(OrgName);


		//step:2 navigate to organization module
		HomePage hp = new HomePage(driver);
		hp.getOrglink().click();

		//step:3 create organization
		OrganisationsPage cop = new OrganisationsPage(driver);
		cop.getCreateneworgbtn().click();

		//step:4 enter all the details and create new organization
		
		CreatingNewOrganisationPage cnop = new CreatingNewOrganisationPage(driver);
		cnop.createOrg(OrgName);

		 Thread.sleep(3000);
		 
		//verify header message expected result
			String header=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
			System.out.println(header);
			System.out.println(OrgName);
            if(header.contains(OrgName)) {
				System.out.println(OrgName+"is created==PASS");
			}else {
				System.out.println(OrgName+"is not created==FAIL");
				
			}
			//verify header orgName info Expected Result
            
		//navigate to contact module
            
        
    		hp.getContactlink().click();
    		
		//step:3 create contact
		
		//step:4 enter all the details and create new contact
    		
		driver.findElement(By.name("lastname")).sendKeys(contactLastName);
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		//switch to child window
		wlib.switchToNewBrowserTab(driver, "module=Accounts");
		
		driver.findElement(By.name("search_text")).sendKeys(OrgName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+OrgName+"']")).click();
		//switch to parent window
		wlib.switchToTab(driver, "module=Accounts");			
		
		 driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		//verify header orgName info Expected Result
	String	 headerinfo1=driver.findElement(By.xpath("//span[@class=\'dvHeaderText\')")).getText();
			if(headerinfo1.contains(contactLastName)) {
				System.out.println(contactLastName + "header verified is==PASS");
			}else {
				System.out.println(contactLastName + "haeder verified is==FAIL");
				
				String actOrgName=driver.findElement(By.id("mouseArea_Organization Name")).getText();
				if(actOrgName.trim().equals(OrgName)) {
					System.out.println(OrgName + " information is created==PASS");
				}else {
					System.out.println(OrgName + " information is not created==FAIL");
					
				}
				driver.quit();
				
		
		
			
			
		}
		
		
		

	}
}

