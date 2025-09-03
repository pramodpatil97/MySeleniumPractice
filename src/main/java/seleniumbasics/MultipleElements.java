package seleniumbasics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {
	//Get total number of links on web page
	//Print the text of links in console
     static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		List<WebElement> links= driver.findElements(By.tagName("a"));
		int totalLinks=links.size();
		System.out.println("Total Number of links= "+totalLinks);
		for(int i=0;i<totalLinks;i++) {
			String text = links.get(i).getText();
			if (text.length()!=0) {
			System.out.println(text);
			}
		}
			System.out.println("---------------");
			
			for(WebElement e: links) {
				String text = e.getText();
				if (text.length()!=0) {
				System.out.println(text);
			
		}
				}
			List<WebElement> images= driver.findElements(By.tagName("img"));
			int totalImages=images.size();
			System.out.println("Total Number of images= "+totalImages);

	}

}
