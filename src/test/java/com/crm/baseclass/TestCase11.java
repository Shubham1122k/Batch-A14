package com.crm.baseclass;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import com.crm.baseclass.DwsLogin;

public class TestCase11 extends DwsLogin{
	
	@Test
	public void tc_001() throws InterruptedException
	{
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	}
}
