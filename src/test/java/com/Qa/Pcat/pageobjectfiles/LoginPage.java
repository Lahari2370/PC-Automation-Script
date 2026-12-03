package com.Qa.Pcat.pageobjectfiles;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ConfigurationUtilities;
import com.Qa.Pcat.Utilities.EncryptionUtils;
import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class LoginPage{
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	String secretKey = "MySecretKey12345"; // 16 bytes
	public LoginPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext)
	{
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	//LoginPage_Locators
	 public final By PCUserName=By.xpath("//input[@name='UserIdentifier']"); 
	 public final By PCPassword=By.xpath("//input[@name='Password']"); 
	 public final By PCLoginBtn=By.xpath("//button[@id='sub']"); 
	 public final By acceptbtn=By.xpath("//button[@data-testid=':privacy-dialog:accept']"); 
	 //public static By =By.xpath(""); 
	 
	 //Action methods
	 public void Login() throws Exception {
		 //Reusable methods
		 String env = ConfigurationUtilities.getProperty("Environment");
			String encryptedUsername = ConfigurationUtilities.getProperty(env + "UserName");
			String encryptedPassword = ConfigurationUtilities.getProperty(env + "Password");

			String decryptedUsername = EncryptionUtils.decrypt(encryptedUsername, secretKey);
			String decryptedPassword = EncryptionUtils.decrypt(encryptedPassword, secretKey);
			
		 reusableMethods.enterText(PCUserName,decryptedUsername);
		 reusableMethods.enterText(PCPassword, decryptedPassword);
		
		 
		 
			/*
			 * driver.findElement(PCUserName).sendKeys(BaseClass.getDataFromPropetyFile(
			 * "PCUserName"));
			 * driver.findElement(PCPassword).sendKeys(BaseClass.getDataFromPropetyFile(
			 * "PCPassword")); driver.findElement(PCLoginBtn).click();
			 * CommonMethods.waitForThePage(driver);
			 * CommonMethods.waitForTheElementToBeVisible(driver, acceptbtn);
			 * CommonMethods.clickOnElement(acceptbtn);
			 */
		}
	 public void launchBrowser() throws InterruptedException
	 {
		 if(testcontext.getDriver()==null)
		 {
			 testcontext.testbase.openBrowser();
		 }
		 
	 }
	 public void openURL() throws InterruptedException, AWTException
	 {
		 testcontext.testbase.openURL();
	 }
	 
	 public void clickOnLoginButton() throws InterruptedException
	 {
		 reusableMethods.clickOnButton(PCLoginBtn);
		 Thread.sleep(1000);
		 reusableMethods.ClickByJavaScript_Executor(acceptbtn);
	 }
	 
}

