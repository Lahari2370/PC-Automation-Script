package com.Qa.Pcat.Stepdefinition;

import java.io.IOException;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class PromotionDependenciesScreenSD {
	TestContextSetup TestContext;
	public PromotionDependenciesScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user should navigate to {string} Dependencies screen")
	public void the_user_should_navigate_to_dependencies_screen(String ExDependencies) throws InterruptedException {
		String ActualDependencies=TestContext.getPageObjectManager().getPromotionDependenciesPage().validatedDependsOnScreen();
		if(ActualDependencies.equals(ExDependencies)) {
			System.out.println(
			        "PASS: Expected = " + ExDependencies + ", Actual = " + ActualDependencies);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExDependencies + ", Actual = " + ActualDependencies);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExDependencies + ", Actual: " + ActualDependencies);
		}
	}


	@And("the user enable no product dependency checkbox")
	public void the_user_enable_no_product_dependency_checkbox() throws Exception {
		try {
			TestContext.getPageObjectManager().getPromotionDependenciesPage().enableNoDependencyCheckbox();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while enabling no product dependancy checkox"+e.getMessage());
			throw e;
		}
	}
	
}

