package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Emailpage extends BaseClass
{
       
	public Emailpage(WebDriver driver)
	{
	
		super(driver);
	}
	
	
	@FindBy(xpath="//input[@id='ap_email_login']")
	WebElement txtmail;
	
	public void setmail(String mail)
	{
	txtmail.sendKeys(mail);
	
}
	
	
	

}