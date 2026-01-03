package orangehrm.testcases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import orangehrm.library.LoginPage;
import utils.AppUtils;

public class AdminLoginTestwithInvalidCredentials extends AppUtils
{

	@Parameters({"uid","pwd"})
	@Test
	public void checkAdminLogin(String uid,String pwd)
	{
		LoginPage lp = new LoginPage();
		lp.login(uid, pwd);
		boolean res = LoginPage.isErrMsgDisplayed();
		Assert.assertTrue(res, "System not displaying Expected Error Message");		
	}
	
	
	
}
