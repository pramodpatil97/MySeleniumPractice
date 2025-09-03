package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToMultipleLevel {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		//div[text()='Add-ons']
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com");	
		By menu1 = By.xpath("(//span[text()='Shop by'])[2]");
		By menu2 = By.linkText("Beverages");
		By menu3 = By.linkText("Tea");
		By menu4 = By.linkText("Green Tea");
		//MultiMenuSubMenuHandling(menu1,menu2,menu3,menu4,"Click");
		
		ElementUtil ele = new ElementUtil(driver);
		ele.MultiMenuSubMenuHandling4(menu1, menu2, menu3, menu4, "Click");

	}
	public static void MultiMenuSubMenuHandling(By menu1,By menu2,By menu3,By menu4,String actionType ) throws InterruptedException {
		Actions act = new Actions(driver);
		if(actionType.equalsIgnoreCase("Click")) {
			driver.findElement(menu1).click();
		}
		else if(actionType.equalsIgnoreCase("mouseHour")){
			act.moveToElement(driver.findElement(menu1)).perform();
		}
		Thread.sleep(2000);
		act.moveToElement(driver.findElement(menu2)).perform();
		Thread.sleep(2000);
		act.moveToElement(driver.findElement(menu3)).perform();
		Thread.sleep(2000);
		driver.findElement(menu4).click();
}
}
