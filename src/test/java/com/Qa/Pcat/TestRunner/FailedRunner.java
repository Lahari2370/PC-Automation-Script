package com.Qa.Pcat.TestRunner;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		 
		glue = "com.Qa.Pcat.Stepdefinition", // Replace with actual path to your step definitions
		features = "src/test/resources/features"
 
)
public class FailedRunner {

}
