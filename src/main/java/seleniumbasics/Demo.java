package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		 browserUtil brUtil = new browserUtil();
	     WebDriver driver= brUtil.initBrowser("Chrome");
	     brUtil.launchUrl("https://helixbeat.com/synergy-human-capital-management");
	     String title = brUtil.getPageTitle();
	     System.out.println(title);
	     
	     By firstName= By.name("input_9");
	     By lastName= By.id("input_4_10");
	     By email = By.xpath("//input[@type='email']");
	     By telephone = By.cssSelector("#input_4_5");
	     By company = By.id("input_4_7");
	     By selectCompany = By.id("input_4_11");
	     By dropdownValue = By.xpath("//*[@id='input_4_11']/option[2]");
	     By submit = By.className("gform_button");
	     By errorMsg = By.tagName("h2");
	     ElementUtil eleUtil = new ElementUtil(driver);
	     eleUtil.doSendKeys(firstName,"Pramod");
	     eleUtil.doSendKeys(lastName,"Patil");
	     eleUtil.doSendKeys(email,"Pramodpatil84@gmail.com");
	     eleUtil.doSendKeys(telephone,"1234567890");
	     eleUtil.doSendKeys(company, "Angel");
	     Thread.sleep(1000);
	     eleUtil.doClick(selectCompany);
	     eleUtil.doClick(dropdownValue);
	     eleUtil.doClick(submit);
	     String err=eleUtil.GetText(errorMsg);
		 System.out.println(err);
	     
	     
	    
	}

}
