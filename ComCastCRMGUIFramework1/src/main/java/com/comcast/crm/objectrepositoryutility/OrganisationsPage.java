package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganisationsPage {
	WebDriver driver;
	public OrganisationsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement createneworgbtn;
	@FindBy(name="search_text")
private WebElement searchedt;
	@FindBy(name="search_field")
	private WebElement searchfedt;
	@FindBy(name= "submit")
	private WebElement submitedt;
	
	public WebElement getCreateneworgbtn() {
		return createneworgbtn;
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