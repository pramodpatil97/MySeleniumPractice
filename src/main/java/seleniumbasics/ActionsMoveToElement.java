package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElement {
     static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		//div[text()='Add-ons']
		driver= new ChromeDriver();
		driver.get("https://www.spicejet.com");
//		Actions act = new Actions(driver);
//		WebElement addOns= driver.findElement(By.xpath("//div[text()='Add-ons']"));
//		//1
//		act.moveToElement(addOns).build().perform();
//		//2
//		//act.moveToElement(addOns).perform();
//		Thread.sleep(5000);
//		driver.findElement(By.xpath("//div[text()='Visa Services']")).click();
		By parentMenu= By.xpath("//div[text()='Add-ons']");
		By childMenu=By.xpath("//div[text()='Visa Services']");
		menuSubMenuHandling(parentMenu,childMenu);
	}
	
	public static void menuSubMenuHandling(By parentMenu,By childMenu ) throws InterruptedException {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(parentMenu)).perform();
		Thread.sleep(5000);
		driver.findElement(childMenu).click();
	}
   public static WebElement getElement(By Locator) {
	   return driver.findElement(Locator);
   }
}
