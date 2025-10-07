package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
WebDriver driver;
public HomePage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
@FindBy(linkText="Organizations")
private WebElement Orglink;

@FindBy(xpath="//a[@href='index.php?module=Contacts&action=index']")
private WebElement contactlink;

@FindBy(linkText="Campaigns")
private WebElement campaignlink;

@FindBy(linkText="Products")
private WebElement productlink;
@FindBy(linkText="More")
private WebElement morelink;


public WebElement getOrglink() {
	return Orglink;
}


public WebElement getContactlink() {
	return contactlink;
}


public WebElement getCampaignlink() {
	return campaignlink;
}





public WebElement getMorelink() {
	return morelink;
}
public void navigateToCamapignPage() {
	Actions act= new Actions(driver);
	act.moveToElement(morelink).perform();
campaignlink.click();
}

	// TODO Auto-generated method stub
	
}


