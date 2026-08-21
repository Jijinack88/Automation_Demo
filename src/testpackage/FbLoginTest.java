package testpackage;

import org.testng.annotations.Test;

import pagepackage.FbCreatePage;
import pagepackage.FbLoginPage;



public class FbLoginTest extends FbLoginBase{
	
@Test
	
	public void fblogin()
	{
		FbLoginPage ob = new FbLoginPage(driver);
		ob.setValues("abcd@gmail.com", "abcd123");
		//ob.login();
	}

@Test
public void createNewAcc()
{
	FbCreatePage acc = new FbCreatePage(driver);
	
	acc.createValues("Jijina", "CK");
	
}

}
