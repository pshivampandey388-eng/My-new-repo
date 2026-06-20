package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Passpage  extends BaseClass
{

	public Passpage(WebDriver driver)
	{
		
		super(driver);
		
	}
	
	@FindBy(xpath="//input[@id='ap_password']")
	
	WebElement password;
	
	
	public void setpass(String passname)
	{
		
		password.sendKeys(passname);
	}
}
