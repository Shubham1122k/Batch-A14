package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DataProviderTask2 
{
	@DataProvider(name = "Strings")
	public Object[][] sender() throws EncryptedDocumentException, IOException
	{
		
		FileInputStream fis = new FileInputStream("F:\\Selenium\\Sheet2.xlsx\\");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Strings");
		
		int row = sh.getPhysicalNumberOfRows();
		int column = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("Row : "+row+", Column : "+column);
		
		Object[][] obj = new Object[row][column];
		
		
		System.out.println("\nREVERSE");
		for(int i=0; i<row; i++)
		{
			for(int j=0; j<column; j++)
			{
				obj[i][j] = sh.getRow(i).getCell(j).toString();
				String a = obj[i][j]+"";
				StringBuilder sb = new StringBuilder(a);
				System.out.println(sb.reverse());
	
			}
		}
		
		System.out.println("\nREMOVE DUPLICATES");
		for(int i=0; i<row; i++)
		{
			for(int j=0; j<column; j++)
			{
				
				obj[i][j] = sh.getRow(i).getCell(j).toString();
				String str = obj[i][j]+"";
				str = str.toLowerCase();
				
				LinkedHashSet<Character> hs = new LinkedHashSet<Character>();
				for(int k=0; k<str.length(); k++)
				{
					hs.add(str.charAt(k));
				}
				System.out.println(hs);
			}
		}
		
		System.out.println("\nCOUNT OF WORDS");
		for(int i=0; i<row; i++)
		{
			for(int j=0; j<column; j++)	
			{
				obj[i][j] = sh.getRow(i).getCell(j).toString();
				String str = obj[i][j]+"";
				str = str.toLowerCase();
				LinkedHashMap<Character, Integer> al = new LinkedHashMap<Character,Integer>();
				for(int k=0; k<str.length(); k++)
				{
					char o = str.charAt(k);
					
					if(al.containsKey(o))
					{
						al.put(o, al.get(o)+1);
					}
					else
					al.put(o, 1);
				}
				System.out.println("Size of "+ str + " : "+al.entrySet());
			}
		}
	
		return obj;
	}
	
	
	@Test(dataProvider = "Strings")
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