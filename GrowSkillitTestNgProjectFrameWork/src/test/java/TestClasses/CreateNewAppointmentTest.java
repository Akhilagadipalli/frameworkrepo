package TestClasses;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClasses.CreateNewAppointmentPage;
import PageClasses.LoginPage;
import Utilities.BaseClass;
import Utilities.ListenersImplementation;

@Listeners(ListenersImplementation.class)
public class CreateNewAppointmentTest extends BaseClass{
	
	@DataProvider(name="bookAppoinment")
	
	public Object [][]dpmethod()
	{
return new Object [][] 
		{
   {"22/04/2026","need to show a dentist for cavities, its urgent"},
   {"23/4/2026","need to visit a phsician"}
   };
	
}//,timeOut=50000
	@Test(dataProvider="bookAppoinment",groups="sanity",retryAnalyzer=Utilities.RetryAnalyzerUtil.class,timeOut=20000)
	public void createNewAppointment(String date, String Description)throws IOException, InterruptedException
	{
		
		LoginTest.executeLogin();
		WebElement ele =driver.findElement(CreateNewAppointmentPage.facilityname());
		Select oselect=new Select(ele);
		oselect.selectByIndex(1);
		driver.findElement(CreateNewAppointmentPage.appDate()).sendKeys(date);
		driver.findElement(CreateNewAppointmentPage.apptDetails()).sendKeys(Description);
		
		
		boolean flag1=driver.findElement(CreateNewAppointmentPage.validateappt()).isDisplayed();
		driver.findElement(CreateNewAppointmentPage.bookappButton()).click();
		Thread.sleep(2000);
		boolean flag2=driver.findElement(CreateNewAppointmentPage.validateapptconfirm()).isDisplayed();
	if(flag1==true && flag2==true) {
		System.out.println("Test script passed!");
	}
	
	}
	
	
	
		
	
}