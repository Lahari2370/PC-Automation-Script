package com.Qa.Pcat.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

public class RegressionRunner {

@CucumberOptions(
		features = "src/test/resources/FeatureFiles/RegressionSuite/PromotionHistoryLandingDetailsPage.feature",

glue = {"com.Qa.Pcat.Stepdefinition","com.Qa.Pcat.Hooks"},
dryRun = false,
monochrome = true,
tags = ("@PromotionHistoryLandingDetailsPage"),
//plugin = { "pretty", "json:target/cucumber-reports/Cucumber.json" ,"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
plugin= {"pretty",  
        "html:target/cucumber-reports.html",  
        "json:target/cucumber.json",
        "com.Qa.Pcat.Utilities.StepListener",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }// Enable ExtentReports
//,plug in = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }
)

public class SanityRunner extends AbstractTestNGCucumberTests {

//	///Parallel Run
	/*
	 * @Override
	 *
	 * @DataProvider(parallel=true) public Object[][] scenarios() { return
	 * super.scenarios();
	 *
	 * }
	 */

}

}
