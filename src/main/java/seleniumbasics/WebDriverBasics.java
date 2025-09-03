package seleniumbasics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverBasics {

	public static void main(String[] args) {
		//1.Open browser
		WebDriver browser = new ChromeDriver();
		//2.Enter URL
		browser.get("https://www.google.com");
		//3.Get the title
		String title = browser.getTitle();
		System.out.println(title);
		//4.validation 
		if(title.equals("Google")) {
			System.out.println("Title is correct---Pass");
		}
		else {
			System.out.println("Title is incorrect---Failed");
		}
		String pageURL = browser.getCurrentUrl();
		System.out.println(pageURL);
		
		if(pageURL.contains("google")) {
			System.out.println("Pass--google contains in url");
		}
		else {
			System.out.println("Failed--google not contains in url");
		}
		//5.close browser
		browser.quit();
	}

}
