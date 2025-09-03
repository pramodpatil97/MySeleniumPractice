package seleniumbasics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch {

	//static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		//driver.get("https://www.google.com/");
		//driver.get("https://www.amazon.in/");
		driver.get("https://www.flipkart.com/");
		

		//By searchLocator = By.id("twotabsearchtextbox");
		By searchLocator = By.xpath("//input[@name='q']");
		//By suggestionsLocator = By.xpath("//div[@class='left-pane-results-container']//div[@class='s-suggestion-container']");
		By suggestionsLocator = By.xpath("//div[@class='YGcVZO _2VHNef']");
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSearch(searchLocator, "macbook", suggestionsLocator, "pro");
	}
}
	
	
//	public static void doSearch(By searchLocator, String searchKey, By suggestionsLocator, String suggestionValue) throws InterruptedException {
//		
//		driver.findElement(searchLocator).sendKeys(searchKey);
//		Thread.sleep(4000);//wait for 4 secs
//
//		List<WebElement> suggList = driver.findElements(suggestionsLocator);
//		System.out.println("total number of suggestions: " + suggList.size());
//
//		for (WebElement e : suggList) {
//			String text = e.getText();
//			System.out.println(text);
//			if (text.contains(suggestionValue)) {
//				e.click();
//				break;
//			}
//		}
//	}
//}
