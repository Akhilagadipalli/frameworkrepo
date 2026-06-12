package PageClasses;

import org.openqa.selenium.By;

public class CreateNewAppointmentPage {
	public static By clikappt() {
		return By.cssSelector("#btn-make-appointment");
	}

	
	
	public static  By facilityname() {
		return By.cssSelector("#combo_facility");	
	}
	
	public static By appDate() {
		return By.cssSelector("#txt_visit_date");
		
	}
	
	public static By apptDetails() {
		return By.cssSelector("#txt_comment");
	}
	
	public static By bookappButton() {
		return By.cssSelector("#btn-book-appointment");
	}
	
//	public static By gotoHomePage() {
//		return By.xpath("//a[text()='Go to Homepage']");
//	}

	public static By validateappt() {
		return By.xpath("//h2[contains(text(),'Make')]");
		//return By.xpath("//h2[text()='Make Appointment']");
		
	}
	public static By validateapptconfirm() {
		return By.xpath("//p[contains(text(),'Please be informed ')]");
	}
}
