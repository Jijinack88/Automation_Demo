package testpackage;

import java.time.Duration;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pagepackage.AutoBasePage;
import pagepackage.AutoHomePage;
import pagepackage.AutoLoginPage;



public class AutoTestPgm {
	
	WebDriver driver;
	AutoBasePage basepage;
	AutoHomePage homepage;
	AutoLoginPage loginpage;
	
	
	@BeforeMethod
	public void setUp()
	{
		driver= new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		basepage= new AutoBasePage(driver);
		homepage = new AutoHomePage(driver);
		loginpage = new AutoLoginPage(driver);
	}
	
	// 1. Verify title

    @Test(priority = 1)
    public void verifyTitle() 
    {
    	String expTitle = "Automation Exercise";
		String actTitle = driver.getTitle();	
		Assert.assertEquals(expTitle,actTitle);
		System.out.println("Title Passed");
        
    }
		
    @Test(priority = 2)
    public void registerUser() 
    {  
        loginpage.registerUser("Jijina","jijina@gmail.com");
    }
    
   

}
