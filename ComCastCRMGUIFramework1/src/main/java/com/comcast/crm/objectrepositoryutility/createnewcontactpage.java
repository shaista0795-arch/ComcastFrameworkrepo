package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class createnewcontactpage {
	WebDriver driver;
	public createnewcontactpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
@FindBy(xpath = "//input[@name='lastname']")
 private WebElement lastnameedit;

@FindBy(name= "support_start_date")
private WebElement startDate;

@FindBy(name= "support_end_date")
private WebElement endDate;

@FindBy(xpath="//input[@title='Save [Alt+S]']")
private WebElement savebtnedit;

public WebElement getLastnameedit() {
	return lastnameedit;
}
public WebElement getSavebtnedit() {
	return savebtnedit;
}

public WebElement getStartDate() {
	return startDate;
}
public WebElement getEndDate() {
	return endDate;
}
public void createContact(String LastName) {
	 getLastnameedit().sendKeys(LastName);
	 getSavebtnedit().click();
	 }

public void createContactWithSupportDate( String LastName,String startDate, String endDate) {
	lastnameedit.sendKeys(LastName);
	getStartDate().clear();
	getStartDate().sendKeys(startDate);
	getEndDate().clear();
	getEndDate().sendKeys(endDate);
	getSavebtnedit().click();
}
}
	
		
	
	

