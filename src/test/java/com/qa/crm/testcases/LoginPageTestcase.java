package com.qa.crm.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.crm.base.TestBase;
import com.qa.crm.pages.LoginPage;

public class LoginPageTestcase extends TestBase
{
	
	LoginPage login;

	public LoginPageTestcase() throws Throwable {
		super();
		
	}
	
	
	
	@BeforeMethod
	public void setuP() throws Throwable
	{
		initialization();
		login = new LoginPage();
		
	}
	
	
	@Test
	public void verifyTitleTest()

	{
		String title=login.verifyTitle();
		Assert.assertEquals(title, "Free CRM", "title is not matching");
	}
	
	@Test
	public void loginMethodTest()
	{
		login.loginMethod(prop.getProperty("username"), prop.getProperty("password"));
		
	}
	

	
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	
	
	
	

	
	

}
