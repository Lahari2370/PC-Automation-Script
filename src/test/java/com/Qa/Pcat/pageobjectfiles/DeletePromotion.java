package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class DeletePromotion {
			
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public DeletePromotion(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver = driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	
	//Delete Functionality
	public final By DeletePromotionLabel= By.xpath("//span[text()='Delete Promotion']");
	public final By PromotionConfirmonDelete= By.xpath("//h1[text()='Are you sure you want to delete this Promotion? This action cannot be undone.']");
	public final By SubmitButtonforDelete= By.xpath("//button[text()='Submit']");
	public final By Ellipce= By.xpath("//button[@data-testid=':case-view:actions']");
	public final By DeletePromotionButtton= By.xpath("//span[text()='Delete Promotion']");
	public final By PromotionsFolder = By.xpath("//span[text()='Promotions']");
	public final By SearchIcon=By.xpath("//button[@data-testid=':list-toolbar:search-button']");
	public final By SearchBar=By.xpath("//input[@data-testid=':list-toolbar:search-input']");
	public final By PromotionNamesinPromoLandingPage=By.xpath("//div[@class='container']//div[@data-col-id='Name'] //a[contains(@class,'sc-iAEawV cDHOAs')]");  //listOff
	
	
	//Action Methods
	public void ClickonPromotionConfirmonDelete() {
		reusableMethods.clickOnButton(DeletePromotionButtton);
	}
	public void ClickonSubmitButtonforDelete() {
		reusableMethods.clickOnButton(SubmitButtonforDelete);
	}
	public void ClickonDeletePromotionButtton() {
		reusableMethods.clickOnButton(DeletePromotionButtton);
	}
	public void ClickonPromotionsFolder() throws InterruptedException {
		reusableMethods.clickOnButton(PromotionsFolder);
		Thread.sleep(2000);
	}
	public String validateDeletePromotionLabel() {
		return reusableMethods.getText(DeletePromotionLabel);
	}
	public String validatePromotionConfirmonDelete() {
		return reusableMethods.getText(PromotionConfirmonDelete);
	}
	public void clickonSearchIcon() {
		reusableMethods.clickOnButton(SearchIcon);
	}
	public void searchwithPromotionName(String PromotionName) throws InterruptedException {
		Actions a = new Actions(driver);
		reusableMethods.waitForElementVisible(SearchBar);
		if(testcontext.PromotionNameWithDate==null) {
			String promotionwithDate=reusableMethods.appendCurrentDate(PromotionName);
		a.sendKeys(driver.findElement(SearchBar), promotionwithDate).keyDown(Keys.ENTER).build().perform();
		Thread.sleep(2000);
		}else {
			a.sendKeys(driver.findElement(SearchBar), testcontext.PromotionNameWithDate).keyDown(Keys.ENTER).build().perform();
			Thread.sleep(2000);
		}
		reusableMethods.Escape(driver);
	}
	
	public void clickOnRequiredPromotionInTable(String promotionName) throws InterruptedException {
		if(testcontext.PromotionNameWithDate==null) {
			String promotionwithDate=reusableMethods.appendCurrentDate(promotionName);
		reusableMethods.handleDynamicDropdown(driver, PromotionNamesinPromoLandingPage, promotionwithDate);
		Thread.sleep(2000);
		}else {
			reusableMethods.handleDynamicDropdown(driver, PromotionNamesinPromoLandingPage, testcontext.PromotionNameWithDate);
			Thread.sleep(2000);
		}
	}
}
