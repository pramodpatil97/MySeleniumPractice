package seleniumbasics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
	static WebDriver driver;
	public static void main(String[] args) {
		//child WebDriverWait(C)----Extend---parent fluent class[until()+individual methods----implements----->Wait[I}----until();
        
		//Explicit wait - applied specific element on the basis of specific condition
		//it will be applicable for all web-elements and for alerts/url/title/windows
		
		 driver = new ChromeDriver();// browser - chrome
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// page
		
		By email=By.id("input-email");
        By pass=By.id("input-password");
        By click=By.xpath("//input[@value='Login']");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement emailEle= wait.until(ExpectedConditions.presenceOfElementLocated(email));
//		emailEle.sendKeys("Pramod");
//        driver.findElement(pass).sendKeys("Pramod");
//        driver.findElement(click).click();
        //waitForElementPresence(email,10).sendKeys("Pramod");
        waitForElementVisible(email,10).sendKeys("Pramod");
        getElement(pass).sendKeys("Pramod");
        getElement(click).click();
        
}
	public static WebElement waitForElementPresence(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		
	}
	public static WebElement waitForElementVisible(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	}
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
}
