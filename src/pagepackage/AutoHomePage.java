package pagepackage;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AutoHomePage {

	WebDriver driver;
	

    // Locator for Signup/Login button
	 @FindBy(css = "a[href='/login']")
	    private WebElement signupLoginButton;
	 
	 

    // Constructor
    public AutoHomePage(WebDriver driver) 
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Verify page title
    public String getTitle() 
    {
        return driver.getTitle();
    }

    // Navigate to Signup/Login page
    public void clickSignupLogin() 
    {
    	signupLoginButton.click();
    	
    }
}
