package Utilities;
import java.io.IOException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

	public static WebDriver driver;
	
	@BeforeMethod(alwaysRun=true)
	public void lanchBrowser() throws IOException {
		ChromeOptions opt =new ChromeOptions();
		opt.addArguments("--disable-notifications");
		opt.addArguments("--disable-password-generation");
		opt.addArguments("--incognito");
		
		
		
		String browserName=FetchDataFromProperty.getDataFromProperty().getProperty("browser");
		String BrowserURL=FetchDataFromProperty.getDataFromProperty().getProperty("url");
		
	    System.out.println("Browser Name: " + browserName);
        System.out.println("Browser URL: " + BrowserURL);
        
		if(browserName.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver(opt);
			driver.get(BrowserURL);
			driver.manage().window().maximize();
		}
		
		if(browserName.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			driver.get(BrowserURL);
			driver.manage().window().maximize();
		}
		
		if(browserName.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
			driver.get(BrowserURL);
			driver.manage().window().maximize();
		}
	}
	
	
	public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
	public static void scrollDown() 
	{
		JavascriptExecutor js =(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,400)","");
		
		
	}
	public void clickByJS(WebElement element) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", element);
	}
	public static void acceptAlert() {
		driver.switchTo().alert().accept();
	}
	
	@AfterMethod(alwaysRun=true)
	public void closeBrowser() {
		driver.quit();
		}
	}


