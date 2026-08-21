package pagepackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class FbCreatePage {

	
WebDriver driver;
	
	@FindBy(xpath = "//input[contains(@placeholder,'First name')]")
	WebElement firstname;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Surname')]")
	WebElement surname;
	
	WebElement DobDay = driver.findElement(By.xpath("//input[contains(@placeholder,'Day')]"));
	Select day=new Select(DobDay)
	DobDay.selectByValue("19");
	
	WebElement monthDts = driver.findElement(By.xpath("//input[contains(@placeholder,'Month')]"));
	Select month = new Select(monthDts);
	month.selectByIndex(03);
	
	WebElement yearDts = driver.findElement(By.xpath("//input[contains(@placeholder,'Year')]"));
	Select year = new Select(yearDts);
	year.selectByVisibleText("1988");
	
	
	public FbCreatePage(WebDriver driver)
	{
		System.out.println("Entered");
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void createValues(String fstname, String sname)
	{
		firstname.sendKeys(fstname);
		surname.sendKeys(sname);
	}
	
	
	
	
}

