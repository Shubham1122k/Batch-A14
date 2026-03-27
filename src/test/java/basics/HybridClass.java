package basics;

import org.testng.annotations.Test;

public class HybridClass {
	public static void main(String[] args) {
		
		System.out.println("From java main method");
	}
	@Test
	public void main1()
	{
		System.out.println("From testing main method");
	}
	
}
