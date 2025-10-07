package com.comcast.crm.orgtest;

import org.testng.AssertJUnit;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganisationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganisationsPage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
@Listeners(com.comcast.crm.listenerutility.listimp.class)
public class CreateOrganisationTest extends BaseClass {
	@Test(groups="smokeTest")
	public void createOrgTest() throws Throwable {
	UtilityClassObject.getTest().log(Status.INFO,"read data from excel");
	
	
//read testScript data from excel file
	String orgName=elib.getStringDtaFromExcel("org", 1, 2)+jlib.getRandomNumber();
	
	//navigate to organisation module
	
	UtilityClassObject.getTest().log(Status.INFO,"navigate to Org Page");
	HomePage hp=new HomePage(driver);
	hp.getOrglink().click();
	
	// click on create organization module
	
	UtilityClassObject.getTest().log(Status.INFO,"navigate to create org page");
	
	OrganisationsPage cnp=new OrganisationsPage(driver);
	cnp.getCreateneworgbtn().click();
	
	//enter all the details and create new organization
	UtilityClassObject.getTest().log(Status.INFO,"create a new org");
	CreatingNewOrganisationPage cnop=new CreatingNewOrganisationPage(driver);
	cnop.createOrg(orgName);
	
	
	UtilityClassObject.getTest().log(Status.INFO, orgName +"====>Create a new Org");
	OrganizationInfoPage oip=new OrganizationInfoPage(driver);
	String actOrgName=oip.getHeaderMsg().getText();
	AssertJUnit.assertEquals(true, actOrgName.contains(orgName));
	
	
	
	}
}
