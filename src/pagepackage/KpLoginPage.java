package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KpLoginPage {
	
	WebDriver driver;
	
	@FindBy(id="ulogin")
	WebElement kpemail;
	
	@FindBy(id="upass")
	WebElement kppass;
	
	@FindBy(id="sub_logbtn")
	WebElement kploginbutton;
	
	public KpLoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String email,String password)
	{
		kpemail.sendKeys(email);
		kppass.sendKeys(password);
	}
	
	public void login()
	{
		kploginbutton.click();
	}
}
