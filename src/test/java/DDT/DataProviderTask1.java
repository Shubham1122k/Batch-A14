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

public class DataProviderTask1 
{
	@DataProvider(name = "Numbers")
	public Object[][] sender() throws EncryptedDocumentException, IOException
	{
		
		FileInputStream fis = new FileInputStream("F:\\Selenium\\Sheet2.xlsx\\");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Numbers");
		
		int row = sh.getPhysicalNumberOfRows();
		int column = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("Row : "+row+", Column : "+column);
		
		
		Object[][] obj = new Object[row][column];
		
		for(int i=0; i<row; i++)
		{
			for(int j=0; j<column; j++)
			{
				obj[i][j] = sh.getRow(i).getCell(j).toString();
				double a = Double.parseDouble(obj[i][j].toString());

				 
				 if(a%2 == 0) System.out.println(a+" : Even");
				 else System.out.println(a+" : Odd");
				 
				 int k;
				 if(a>1)
				 {
				 for( k=2; k<=a/2; k++)
				 {
					 if(a%k==0) break;
				 }
				 
				 if(k>a/2)
				 {
					 System.out.println(a+" : is prime");
				 }
				 }
			}
		}
	
		return obj;
	}
	
	@Test(dataProvider = "Numbers")
	public void reciever(String userName, String password) throws InterruptedException 
	{
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(1000);
////		
//		driver.findElement(By.xpath("//a[text()='Log in']")).click();
//		driver.findElement(By.className("email")).sendKeys(userName);
//		driver.findElement(By.id("Password")).sendKeys(password);
//		driver.findElement(By.cssSelector(".button-1.login-button")).click();
//		Thread.sleep(1500);
//		driver.close();
		
	}
}