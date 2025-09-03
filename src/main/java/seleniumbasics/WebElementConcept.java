package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {
	
	static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		//1st approch
//		driver.findElement(By.id("input-email")).sendKeys("Pramod@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("@pramod123");
		//2nd approch
//		WebElement emailEle = driver.findElement(By.id("input-email"));
//		WebElement passEle= driver.findElement(By.id("input-password"));
//		
//		emailEle.sendKeys("Pramod@gmail.com");
//		passEle.sendKeys("@pramod123");
		
		// 3rd approach :- By locator
//		By email = By.id("input-email");
//		By pass = By.id("input-password");
//		
//		WebElement emailEle = driver.findElement(email);
//		WebElement passEle= driver.findElement(pass);
//		
//		emailEle.sendKeys("Pramod@gmail.com");
//		passEle.sendKeys("@pramod123");
		
		//4th approach:- By locator with generic util
//		By email = By.id("input-email");
//        By pass = By.id("input-password");
//        getElement(email).sendKeys("Pramod@gmail.com");
//        getElement(pass).sendKeys("@pramod123");
		
		//5th approach:- By locator with generic util getElement+sendkeys
//		By email = By.id("input-email");
//        By pass = By.id("input-password");
//        
//        doSendKeys(email,"Pramod@gmail.com");
//        doSendKeys(pass, "@pramod123");
		
		//6th approach
		By email = By.id("input-email");
        By pass = By.id("input-password");
        ElementUtil eleUtil = new ElementUtil(driver);
        eleUtil.doSendKeys(email,"Pramod@gmail.com");
        eleUtil.doSendKeys(pass, "@pramod123");

	}
//	public static void doSendKeys (By locator, String value) {
//		getElement(locator).sendKeys(value);
//	}
//	public static WebElement getElement(By locator) {
//		return driver.findElement(locator);
//	}

}
