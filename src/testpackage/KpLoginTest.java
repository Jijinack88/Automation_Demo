package testpackage;

import org.testng.annotations.Test;

import pagepackage.KpLoginPage;

public class KpLoginTest extends KpLoginBase {
	
	@Test
	public void testLogin()
	{
		KpLoginPage ob = new KpLoginPage(driver);
		ob.setValues("abcd@gmail.com", "abcd123");
		ob.login();
	}
	

}
