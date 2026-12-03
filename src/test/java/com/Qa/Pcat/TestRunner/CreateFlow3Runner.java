package com.Qa.Pcat.TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/FeatureFiles/EndToEndFlow/CreateSPP.feature",

glue = {"com.Qa.Pcat.Stepdefinition","com.Qa.Pcat.Hooks"},
dryRun = false,
monochrome = true,
//tags = ("@Test2 or @Test1"),
tags = ("@CreateFlow3"),
plugin = {"pretty",  
        "html:target/cucumber-reports.html",  
        "json:target/cucumber.json",
        "com.Qa.Pcat.Utilities.StepListener",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
//,plug in = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }
)
public class CreateFlow3Runner  extends AbstractTestNGCucumberTests{

	
}
