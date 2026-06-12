package PageClasses;

import org.openqa.selenium.By;

public class LoginPage {
    public static By hamburgermenu() {
	return By.xpath("//a[@id='menu-toggle']");
    }
    
    public static By loginButton() {
    	return By.xpath("//*[text()='Login']");
    }
    
    public static By Username() {
    	return By.xpath("//input[@id='txt-username']");
    	
    }
    public static By Password() {
    	return By.xpath("//input[@id='txt-password']");
    }
    
    public static By clickLogin() {
    	return By.xpath("//*[@type='submit']");
    }
}

































