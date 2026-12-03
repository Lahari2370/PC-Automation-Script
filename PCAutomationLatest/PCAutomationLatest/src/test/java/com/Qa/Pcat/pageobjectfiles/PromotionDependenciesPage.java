package com.Qa.Pcat.pageobjectfiles;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class PromotionDependenciesPage {
	WebDriver driver;
	ReusableMethods reusableMethods;
	TestContextSetup testcontext;
	public PromotionDependenciesPage(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver=driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}
	 public static By NoProductDependencyCheckbox=By.xpath("//label[text()='No product dependency']");
	 public static By DependenciesScreen=By.xpath("//h4[text()='Dependencies']");
	 public static By dependsOnProductsDropdown=By.xpath("//input[@data-testid='Depends On Products:combo-box:control']");
	 public static By dependsOnProductsDropdownValues=By.xpath("//li[@data-testid=':menu-item:']");      //Listoff
	 public static By NextButton=By.xpath("//button[text()='Next']");
	 
	 //Action Methods
	 public String validatedDependsOnScreen() {
		 return reusableMethods.getText(DependenciesScreen);
		}

		public void enableNoDependencyCheckbox() throws IOException {
			reusableMethods.clickOnButton(NoProductDependencyCheckbox);
		}
		
}
