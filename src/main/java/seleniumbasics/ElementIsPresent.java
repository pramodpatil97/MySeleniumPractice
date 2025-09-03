package seleniumbasics;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class ElementIsPresent {


	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		By emailId = By.id("input-email");//---> 1
		By forgotPwdLink = By.linkText("Forgotten Password");//--->2

//		List<WebElement> eleList = driver.findElements(emailId);//size=1;
//		System.out.println(eleList.size());
//		
//		if(eleList.size() == 1) {
//			System.out.println("element is present on the page");
//		}
//		else {
//			System.out.println("element is not present on the page");
//		}
		ElementUtil elUtl = new ElementUtil(driver);
		
		if(elUtl.isElementExist(emailId)) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
		
		if(elUtl.isElementExist(forgotPwdLink, 2)) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
	}

	
	

}
