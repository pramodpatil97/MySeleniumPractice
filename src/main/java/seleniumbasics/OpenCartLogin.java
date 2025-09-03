package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenCartLogin {

	public static void main(String[] args) {
		browserUtil brUtil = new browserUtil();
	     WebDriver driver= brUtil.initBrowser("Chrome");
	     brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
	     String title = brUtil.getPageTitle();
	     VerificationUtil.verifyEquals(title, "Account Login");
	     By email = By.id("input-email");
	     By pass = By.id("input-password");
	     ElementUtil eleUtil = new ElementUtil(driver);
	     eleUtil.doSendKeys(email,"Pramod@gmail.com");
	     eleUtil.doSendKeys(pass, "@pramod123");
         brUtil.quitBrowser();
	}

}
