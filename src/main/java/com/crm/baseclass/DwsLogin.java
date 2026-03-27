package com.crm.baseclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsLogin {
	
public static WebDriver driver = null;
	
	@BeforeClass
	public static void preCondition() throws InterruptedException
	{
		String browser = "chrome";
		
		if(browser.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		else if(browser.equals("firefor"))
		{
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com/");
	}
	@BeforeMethod
	public static void login() throws InterruptedException
	{
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys("nartawarsiddhant1@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.name("Password")).sendKeys("Sidd@123");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(2000);
	}
	
	@AfterMethod
	public static void logout()
	{
		driver.findElement(By.linkText("Log out")).click();
	}
	
	@AfterClass
	public static void postCondition()
	{
		driver.close();
	}

}
