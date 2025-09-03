package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageTest {

	public static void main(String[] args) {
     browserUtil brUtil = new browserUtil();
     WebDriver driver= brUtil.initBrowser("Chrome");
     brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
     String title = brUtil.getPageTitle();
     VerificationUtil.verifyEquals(title, "Account Login");
     String appUrl = brUtil.getPageURL();
     VerificationUtil.verifyContains(appUrl, "route=account/login");
     By email = By.id("input-email");
     By pass = By.id("input-password");
     By loginBtn = By.xpath("//input[@value='Login']");
     ElementUtil eleUtil = new ElementUtil(driver);
     eleUtil.doSendKeys(email,"Pramodpatil84@gmail.com");
     eleUtil.doSendKeys(pass, "@pramod123");
     eleUtil.doClick(loginBtn);
     

    // brUtil.quitBrowser();
     

	}

}
