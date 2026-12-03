package com.Qa.Pcat.TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/resources/FeatureFiles/EndToEndFlow",

glue = "stepDefination",
dryRun = false,
monochrome = true,
//tags = ("@Test2 or @Test1"),
tags = ("@CreatePromotion_Sanity"),
plugin = { "pretty", "json:target/cucumber-reports/Cucumber.json" ,"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
//,plug in = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" }
)
public class PromotionRunner extends AbstractTestNGCucumberTests{

}
