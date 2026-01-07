package com.qa.crm.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.crm.base.TestBase;

public class LoginPage extends TestBase
{
	


	public LoginPage() throws Throwable {
		super();
		
	}

	@FindBy(name="email")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//*[text()='Login']")
	WebElement loginaction;
	
	
	public void LoginPage() throws Throwable
	{
		PageFactory.initElements(driver, this);
	}
	
	
	public String verifyTitle()
	{
		return driver.getTitle();
	}
	
	public void loginMethod(String us ,String pwd)
	{
		username.sendKeys(us);
		password.sendKeys(pwd);
		loginaction.click();
		
		
	}
	
	
	
	
	
	

}
