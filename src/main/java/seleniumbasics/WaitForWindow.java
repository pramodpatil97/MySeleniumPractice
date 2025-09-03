package seleniumbasics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitForWindow {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
		
//		JavaScriptUtil jsutil = new JavaScriptUtil(driver);
//		jsutil.scrollPageDown();
		
		Actions act = new Actions(driver);
		act.click(driver.findElement(By.linkText("Data Security Promise"))).perform();
		
		waitForWindow(2,5);
		
	}
	
	public static boolean waitForWindow(int epxectedNoOfWindows, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

		try {
			return wait.until(ExpectedConditions.numberOfWindowsToBe(epxectedNoOfWindows));
		} catch (TimeoutException e) {
			System.out.println("expected URL value : "+ epxectedNoOfWindows + " is not present");
		}

		return false;
	}


	}
