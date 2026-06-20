package TestNg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
//import com.beust.jcommander.Parameter;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Blue {
	
	
	WebDriver driver;

	@BeforeClass()
	@Parameters({"browser"})
     void login(String browser) throws InterruptedException
     {
    	 switch(browser)
    	 {
    	 
    	 case "chrome":driver=new ChromeDriver(); break;
    	 case "edge":driver=new EdgeDriver(); break;
      
    	 
    	 }
    	 
     }
    	 
    	 @Test()
    	 void openapp()
    	 {
    	 
    	 driver.get("https://practice.expandtesting.com/login");
    	 
    	 System.out.println(driver.getTitle());
    	 
    	 
   
	
}
}
