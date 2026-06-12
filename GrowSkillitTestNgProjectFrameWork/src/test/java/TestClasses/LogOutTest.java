package TestClasses;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.LogOut;
import PageClasses.LoginPage;
import Utilities.BaseClass;
import Utilities.ListenersImplementation;

@Listeners(ListenersImplementation.class)
public class LogOutTest extends BaseClass{
@Test(priority=3,groups="sanity",retryAnalyzer=Utilities.RetryAnalyzerUtil.class,timeOut=20000)
	public static void Logout() throws IOException, InterruptedException {
		LoginTest.executeLogin();
		driver.findElement(LoginPage.hamburgermenu()).click();
		driver.findElement(LogOut.logoutButton()).click();
		
		
	}
}
