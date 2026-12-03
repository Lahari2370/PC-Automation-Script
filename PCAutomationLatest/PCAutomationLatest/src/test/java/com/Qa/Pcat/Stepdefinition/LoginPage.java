package com.Qa.Pcat.Stepdefinition;

import java.awt.AWTException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginPage{
	TestContextSetup TestContext;
	public LoginPage(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}
	 @Given("the user navigates to the application URL")
	 public void the_user_navigates_to_the_application_url() throws InterruptedException, AWTException {
		 try {
		 TestContext.getPageObjectManager().getLoginPage().launchBrowser();
		 TestContext.getPageObjectManager().getLoginPage().openURL();
		 }
		 catch(Exception e)
		 {
			 System.out.println("An error occurred while opening the browser or URL: " + e.getMessage());
				e.printStackTrace();
		 }
	 }
	 
	 @When("the user enters valid login credentials")
	 public void the_user_enters_valid_login_credentials() throws Exception {
		 try {
		 TestContext.getPageObjectManager().getLoginPage().Login();
		 }
		 catch(Exception e)
		 {
			 System.out.println("An error occurred while adding the credentials" + e.getMessage());
				e.printStackTrace();
		 }
	 }
	 @And("clicks on the login button")
	 public void clicks_on_the_login_button() throws InterruptedException {
		 try {
			 TestContext.getPageObjectManager().getLoginPage().clickOnLoginButton();
			 }
			 catch(Exception e)
			 {
				 System.out.println("An error occurred while clicking on login button" + e.getMessage());
					e.printStackTrace();
					throw e;
			 }
		
	 }
	
}
