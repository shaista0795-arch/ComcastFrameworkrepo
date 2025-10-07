package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactspage {
	WebDriver driver;
	public contactspage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//img[@title='Create Contact...']")
private WebElement createnewcontactbtn;
	
	@FindBy(name="search_text")
private WebElement searchedt;
	@FindBy(name="search_field")
	private WebElement searchfedt;
	@FindBy(name= "submit")
	private WebElement submitedt;
	@FindBy(className="dvHeaderText")
	private WebElement headermsg;
	@FindBy(id="dt1view_Last Name")
	private 	WebElement lastname;
	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getHeadermsg() {
		return headermsg;
	}
	public WebElement getCreatenewcontactbtn() {
		return createnewcontactbtn;
	}
	public WebElement getSearchedt() {
		return searchedt;
	}
	public WebElement getSearchfedt() {
		return searchfedt;
	}
	public WebElement getSubmitedt() {
		return submitedt;
	}
}
	