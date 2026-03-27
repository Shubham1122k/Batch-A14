package basics;

import static org.testng.Assert.fail;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreatingDependency2 {
	
	@Test(timeOut = 1000)
	public void createAc() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.royalchallengers.com/");
		Thread.sleep(3000);
		driver.close();
		
		fail("account is not create ");
	}
	@Test(dependsOnMethods = "createAc")
	public void updateAcc() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.chennaisuperkings.com/");
		Thread.sleep(3000);
		driver.close();
	}
	@Test(dependsOnMethods = "createAc")
	public void deleteAcc() throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.mumbaiindians.com/");
		Thread.sleep(3000);
		driver.close();
	}
	

}