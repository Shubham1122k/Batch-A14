package DDT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataProviders {
	@DataProvider(name = "dwsLogin")
	public Object[][] sender()
	{
		Object[][] obj = new Object[3][2];
		obj[0][0] = "admi+n01@gmail.com";
		obj[0][1] = "admin01";
		obj[1][0] = "admin02@gmail.com";
		obj[1][1] = "admin02";
		obj[2][0] = "adm.com";
		obj[2][1] = "Dipanshu123";

		return obj;
	}
	
	@Test(dataProvider = "dwsLogin")
	public void reciever(String userName, String password) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		driver.findElement(By.className("email")).sendKeys(userName);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(1500);
		driver.close();
		
	}
}