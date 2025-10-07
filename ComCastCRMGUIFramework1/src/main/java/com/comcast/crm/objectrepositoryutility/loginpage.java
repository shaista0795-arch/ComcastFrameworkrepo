package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.basetest.BaseClass;
/**
 * @author Shaista
 * 
 */
public class loginpage extends BaseClass  {
	WebDriver driver;
	public loginpage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		this.driver=driver;
	}
@FindBy(name="user_name")
 private WebElement useredt;
@FindBy(name="user_password")
 private WebElement passwordedt;
@FindBy(id="submitButton")
 private WebElement loginbtn;
public WebElement getUseredt() {
	return useredt;
}
public WebElement getPasswordedt() {
	return passwordedt;
}
public WebElement getLoginbtn() {
	return loginbtn;
}

//provide action(business)
public void logintoapp( String url,String username ,String password) {
wlib.waitForPageToLoad(driver);
driver.get(url);
driver.manage().window().maximize();
	 useredt.sendKeys("admin");
	passwordedt.sendKeys("admin");
	loginbtn.click();
}
}
	
