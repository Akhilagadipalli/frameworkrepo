package TestClasses;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ConstantsData.ConstantData;
import PageClasses.LoginPage;
import Utilities.BaseClass;
import Utilities.FetchDataFromExcel;
import Utilities.ListenersImplementation;
@Listeners(ListenersImplementation.class)
public class LoginTest extends BaseClass{
@Test(priority=0,groups="regression",retryAnalyzer=Utilities.RetryAnalyzerUtil.class,timeOut=30000)
	public static void executeLogin() throws IOException, InterruptedException {
		driver.findElement(LoginPage.hamburgermenu()).click();
		driver.findElement(LoginPage.loginButton()).click();
		//Thread.sleep(3000);
		scrollDown();
		driver.findElement(LoginPage.Username()).sendKeys(FetchDataFromExcel.getuserCredentials(1, 0));
		driver.findElement(LoginPage.Password()).sendKeys(FetchDataFromExcel.getuserCredentials(1, 1));
		driver.findElement(LoginPage.clickLogin()).click();
		
		Assert.assertEquals(ConstantData.Actual_Urlof_Login,"https://katalon-demo-cura.herokuapp.com/profile.php#login" );
		Thread.sleep(3000);
	}
}


