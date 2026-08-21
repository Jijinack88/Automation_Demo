package pagepackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


public class AutoBasePage {
	WebDriver driver;
	WebDriverWait wait;
	
		
	public AutoBasePage(WebDriver driver)
	{
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
	}
	
		
	public String getPageTitle()
	{
		return driver.getTitle();
	}

}
