package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataProviderAndDDT 
{
	@DataProvider(name = "Sheet1")
	public Object[][] sender() throws EncryptedDocumentException, IOException
	{
		
		FileInputStream fis = new FileInputStream("F:\\Selenium\\Sheet1.xlsx\\");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		
		int row = sh.getPhysicalNumberOfRows();
		int column = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("Row : "+row+", Column : "+column);
		
		
		Object[][] obj = new Object[row][column];
		
		for(int i=0; i<row; i++)
		{
			for(int j=0; j<column; j++)
			{
				obj[i][j] = sh.getRow(i).getCell(j).toString();
			}
		}
	
		return obj;
	}
	
	@Test(dataProvider = "Sheet1")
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