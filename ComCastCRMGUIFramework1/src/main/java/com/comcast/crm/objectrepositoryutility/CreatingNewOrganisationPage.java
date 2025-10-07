package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganisationPage {
	WebDriver driver;
	public CreatingNewOrganisationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
@FindBy(name="accountname")
 private WebElement orgNameedit;
@FindBy(xpath="//input[@title='Save [Alt+S]']")
private WebElement savebtnedit;
@FindBy(name="industry")
 private WebElement industryDB;
public WebElement getOrgNameedit() {
	return orgNameedit;
}
public WebElement getSavebtnedit() {
	return savebtnedit;
}
public void createOrg(String OrgName) {
	 orgNameedit.sendKeys(OrgName);
	 savebtnedit.click();
	 }
public void createOrg(String OrgName,String industry) {
	orgNameedit.sendKeys(OrgName);
	Select sel=new Select(industryDB);
	sel.selectByVisibleText(industry);
	savebtnedit.click();
}

}