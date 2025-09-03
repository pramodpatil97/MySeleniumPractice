package seleniumbasics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitConcept {
	
	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();// browser - chrome
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//Login page wait is 20sec
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");// page
        //implicit wait - applied globally once it will applied it will be there through out the session
		//it will be applicable for all web-elements and only web elements	
		//it will not applicable for alerts/url/title/windows
		
		driver.findElement(By.id("input-email")).sendKeys("Pramod");
        driver.findElement(By.id("input-password")).sendKeys("Pramod");
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        
        //homepage wait is 5 sec
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        //porfolio wait is 10 sec
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        //so this is not good practice and to over come this problem will use explicit wait.
}
}
