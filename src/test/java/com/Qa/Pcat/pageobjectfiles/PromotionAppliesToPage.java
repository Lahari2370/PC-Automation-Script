package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionAppliesToPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionAppliesToPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	 public static By AppliesToScreen=By.xpath("//h4[text()='Applies To']");
	 public static By ProductsDropdown=By.xpath("//div[@class='sc-gswNZR gqRUyq']//input[@data-testid='Products:combo-box:control']");
	 public static By ProductDropdownValues=By.xpath("//li[@data-testid=':menu-item:']//span[@class='sc-bcXHqe iARAcu']");       //ListOff
	 public static By AllProductsCheckbox=By.xpath("//label[text()='All Products']");
	 public static By ApplyTypeDropdown=By.xpath("//select[@data-testid='Apply Type:select:control']");
	 public static By ApplyTypeValues=By.xpath("//select[@data-testid='Apply Type:select:control']/option");
	 public static By NextButton=By.xpath("//button[text()='Next']");
	
	 //Action Methods
	 public String validateAppliesToScreen() {
			return reusableMethods.getText(AppliesToScreen);
		}
	 
	 public void selectProductFromDropdown(String ProductName) throws InterruptedException {
			reusableMethods.clickOnButton(ProductsDropdown);
			if(testcontext.ProductNameWithDate==null) {
				String productwithDate=reusableMethods.appendCurrentDate(ProductName);
				reusableMethods.handleDynamicDropdownWithTyping(ProductsDropdown, ProductDropdownValues, productwithDate);
			}
			else
			{
			reusableMethods.handleDynamicDropdownWithTyping(ProductsDropdown, ProductDropdownValues, testcontext.ProductNameWithDate);
			
			}
		}
}
