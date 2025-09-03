package seleniumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserRegistration {

	public static void main(String[] args) {
		 browserUtil brUtil = new browserUtil();
	     WebDriver driver= brUtil.initBrowser("Chrome");
	     brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	     String title = brUtil.getPageTitle();
	     VerificationUtil.verifyEquals(title, "Register Account");
	    
	     By firstName = By.name("firstname");
	     //)
	     By lastName = By.cssSelector("#input-lastname");
	     By email = By.id("input-email");
	     By telephone = By.id("input-telephone");
	     By pass = By.id("input-password");
	     By confirmPass = By.id("input-confirm");
	     By privacyCheckBox = By.name("agree");
	     By continueBtn = By.xpath("//input[@value='Continue']");
	     By accountConfText=By.xpath("//h1[normalize-space()='Your Account Has Been Created!']");
	     By warningAlert = By.xpath("//div[@class='alert alert-danger alert-dismissible']");
	     
	     ElementUtil eleUtil = new ElementUtil(driver);
	     eleUtil.doSendKeys(firstName,"Pramod");
	     eleUtil.doSendKeys(lastName,"Patil");
	     eleUtil.doSendKeys(email,"Pramodpatil84@gmail.com");
	     eleUtil.doSendKeys(telephone,"1234567890");
	     eleUtil.doSendKeys(pass, "@pramod123");
	     eleUtil.doSendKeys(confirmPass, "@pramod123");
	     eleUtil.doClick(privacyCheckBox);
	     eleUtil.doClick(continueBtn);
	     
	     String accountText = "";
	     String warnText = "";

	     if (eleUtil.isElementPresent(accountConfText)) {
	         accountText = eleUtil.GetText(accountConfText);
	     }

	     if (eleUtil.isElementPresent(warningAlert)) {
	         warnText = eleUtil.GetText(warningAlert);
	     }

	     if ("Your Account Has Been Created!".equalsIgnoreCase(accountText)) {
	         System.out.println("User registered successfully");
	     } else if ("Warning: E-Mail Address is already registered!".equalsIgnoreCase(warnText)) {
	         System.out.println("Please enter the correct email address");
	     } else {
	         System.out.println("Something went wrong");
	     }       
	}
}
