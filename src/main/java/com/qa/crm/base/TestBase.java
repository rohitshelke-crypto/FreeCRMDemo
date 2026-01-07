package com.qa.crm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.qa.crm.util.TestUtil;

public class TestBase
{
	public Properties prop;
	public WebDriver driver;
	
	
	public  TestBase() throws Throwable 
	{
		prop= new Properties();
		
		FileInputStream fl = new FileInputStream("C:\\Users\\Home\\Documents\\Automation_2026\\FreeCRMTestR\\src\\main\\java\\com\\qa\\crm\\config\\config.properties");
		
		prop.load(fl);
		
	}
	
	public void initialization()
	{
		
		String browsername=(prop.getProperty("browser"));
		
		if (browsername.equals("chrome"))
		{
			System.getProperty("webdriver.driver.chrome", "C:\\Users\\Home\\Documents\\Automation_2026\\Chromedriver-supported\\chromedriver.exe");
			driver = new ChromeDriver();
			
			
		}else  if(browsername.equals("firefox"))
		{
			System.getProperty("webdriver.gecko.chrome", "C:\\Users\\Home\\Documents\\Automation_2026\\Chromedriver-supported\\chromedriver.exe");
			driver = new FirefoxDriver();
			
		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(TestUtil.IMPLICIT_WAIT, TimeUnit.SECONDS);
		driver.manage().timeouts().pageLoadTimeout(TestUtil.IMPLICIT_WAIT, TimeUnit.SECONDS);
		
		driver.get(prop.getProperty("url"));
		
		
	}
	

}
