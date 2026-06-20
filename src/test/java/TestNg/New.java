package TestNg;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class New {

	
	
	@BeforeClass
	
	void drunk()
	{
		
		
		
		System.out.println("shivam is drunk");
	}
	
	
	@AfterClass
	
	void wear()
	{
		
		System.out.println("Shivam is wearing");
	
	}
	
	
	@BeforeMethod
	
	void eat()
	{
		
		
		System.out.println("shivam is eating");
	}
	
	
	@AfterMethod
	
	void drink()
	{
		
		System.out.println("shivam is drinking");
		
		
	}
	
	@Test(priority=200)
	void oprnapp()

  {
	System.out.println("This is first method");
	
	
  }
    
	@Test(priority=400)
	void login()
	{
		
		System.out.println("This is second method");
		
		
	}
	
	
	@Test(priority=500)
	void logout()
	{
		
		System.out.println("This is third method");
		
		
	}
	
	
	@BeforeTest
	
	void old()
	{
		
		
		System.out.println("shivam bring new car");
	}
	
	
	@AfterTest
	void explore()
	{
		
		System.out.println("shivam is exploring");
		
		
	}
	
	
	
	
	
}