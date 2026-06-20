package testCases;

import java.time.Duration;

//import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
//import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import pageObjects.Emailpage;
import pageObjects.Homepage;
import pageObjects.Passpage;

public class VerrifyTitle 
{

	
     public WebDriver driver;
	
	
	
	@Test
	public void  pagetitle() throws InterruptedException
	{
		//Thread.sleep(3000);
		
		Emailpage ep= new Emailpage(driver);
		
		Thread.sleep(3000);
		
		ep.setmail("shivamirctc2024@gmail.com");
		
		ep.click();
		
		Passpage pp= new Passpage(driver);
		
		Thread.sleep(3000);
		
		pp.setpass("Agrim@1234");
		
		Homepage hp= new Homepage(driver);
		
		Thread.sleep(3000);
		
	String actutaltitle= hp.getPageTitle();
	
	 String expectedTitle =
	            "Amazon.com. Spend less. Smile more.";
		 
	 Assert.assertTrue(
		        actutaltitle.toLowerCase().contains("amazon"));
		
	}
	
	@BeforeClass
	public void setup()
	{
		
		 driver = new ChromeDriver();
		
		driver.get("https://www.amazon.com/");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	@AfterClass
	public void teardown()
	{
		
		driver.quit();
		
	}
	
}
