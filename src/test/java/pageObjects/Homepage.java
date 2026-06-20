package pageObjects;

import org.openqa.selenium.WebDriver;

public class Homepage extends BaseClass
{
    
	
	
	public Homepage (WebDriver driver)
	{
		super(driver);
		
		
	}
	
	
	public String getPageTitle()
    {
        return driver.getTitle();
    }
}
