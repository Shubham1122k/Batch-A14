package crossbrowsertesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
	public static WebDriver driver = null;

	@Test
public void main() throws InterruptedException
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
}