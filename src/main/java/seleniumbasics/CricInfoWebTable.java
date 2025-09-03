package seleniumbasics;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CricInfoWebTable {
     static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver= new ChromeDriver();
		driver.get("https://www.espncricinfo.com/series/india-in-england-2025-1445348/england-vs-india-3rd-test-1448351/full-scorecard");	
    	String wicketTakerInfo= getWicketInfo("Zak Crawley");
    	System.out.println(wicketTakerInfo);
    	wicketTakerInfo= getWicketInfo("Joe Root");
    	System.out.println(wicketTakerInfo);
    	List<String> zakScoreCard = getBatsmanInfo("Zak Crawley");
    	System.out.println(zakScoreCard);
    	List<String> joeScoreCard = getBatsmanInfo("Joe Root");
    	System.out.println(joeScoreCard);
		}
	    public static List<String> getBatsmanInfo(String Batsman) {
		List<WebElement> getBatsmanInfoList = driver
				.findElements(By.xpath("//span[text()='"+Batsman+"']/ancestor::td/following-sibling::td[contains(@class,'ds-w-0')]"));

		System.out.println(getBatsmanInfoList.size());
		List<String> scoreCard = new ArrayList<String>();//[], pc=0
		
		for (WebElement e : getBatsmanInfoList) {
			String text = e.getText();
			if(text.length()!=0) {
			System.out.println(text);
			}
			scoreCard.add(text);
		}
		return scoreCard;
	}
		
	public static String getWicketInfo(String userName) {
		String wicketTakerName=driver.findElement(By.xpath("//span[text()='"+userName+"']/ancestor::td/following-sibling::td/child::span/span")).getText();
		return wicketTakerName;
		}
     
}
