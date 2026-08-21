package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AutoLoginPage extends AutoBasePage {

	@FindBy(name = "name")
    private WebElement username;
	@FindBy(name = "email")
    private WebElement useremail;
    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;
  	
	
	public AutoLoginPage(WebDriver driver) {
		super(driver);
		
	}	
	
     public void registerUser(String name, String email) 
     {
      username.sendKeys(name);
      useremail.sendKeys(email);
      signupButton.click();
    }

    
	
     
}
