package seleniumbasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class browserUtil {
	WebDriver driver;
	public WebDriver initBrowser(String browserName) {
		System.out.println("browserName: "+browserName);
		switch (browserName.trim().toLowerCase()) {
		case "chrome": 
			driver= new ChromeDriver();
			break;
		case "edge": 
			driver= new EdgeDriver();
		break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "safari": 
			driver= new SafariDriver();
		break;
		
		default:
			System.out.println("Plz enter correct browser: "+browserName);
			throw new BrowserExecption("----Invalid Browser-----");
		}
		return driver;
		
	}
	public void  launchUrl(String url) {
		System.out.println("application url: "+url);
		if (url==null) {
			throw new BrowserExecption("----Invalid app url--Url cannot be null-----");
		}
		if (url.indexOf("http")!=0) {
			throw new BrowserExecption("----Invalid app url--http(s) is missing-----");
		}
		driver.get(url);
	}
	public String getPageTitle() {
		return driver.getTitle();
	}
	public String getPageURL() {
		return driver.getCurrentUrl();
	}
	public void closeBrowser() {
		driver.close();
	}
	public void quitBrowser() {
		driver.quit();
	}

}
