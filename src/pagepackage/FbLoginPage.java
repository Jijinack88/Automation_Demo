package pagepackage;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {

		WebDriver driver;
	
		@FindBy(name="email")
		WebElement fbemail;                                    
	
		@FindBy(name="pass") 
		WebElement fbpass;
	 // Login button
		@FindBy(name = "login")
		WebElement loginButton;
	 
	// Create new account button
	    @FindBy(xpath = "//a[contains(text(),'Create new account')]")
	    WebElement createButton;

	public FbLoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String email,String password)
	{
		fbemail.sendKeys(email);
		fbpass.sendKeys(password);
		
	}
	
	public void clickLogin()
	{
		loginButton.click();
	}
	
	public void clickCreate()
	{
		
		createButton.click();
		
		//Get current URL
		System.out.println("Current URL : " + driver.getCurrentUrl());
	}
}

