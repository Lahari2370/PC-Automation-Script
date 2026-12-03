package com.Qa.Pcat.Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.Qa.Pcat.Hooks.Hooks;
import com.Qa.Pcat.TestBase.TestBase;
import com.aventstack.extentreports.Status;

public class TestNGListeners extends TestBase implements ITestListener{
//	  @Override
//	    public void onStart(ITestContext context) {
//	        initializeExtentReports();
//	        System.out.println("Test execution started: " + context.getName());
//	    }
//
//	    @Override
//	    public void onTestStart(ITestResult result) {
//	        String scenarioName = Hooks.getScenarioName(); // Fetch scenario safely
//	        if (scenarioName.equals("Unknown Scenario")) {
//	            System.out.println("Warning: Scenario name is still 'Unknown Scenario'. Retrying...");
//	            try {
//	                Thread.sleep(200); // Small delay to allow hooks to initialize
//	                scenarioName = Hooks.getScenarioName();
//	            } catch (InterruptedException e) {
//	                Thread.currentThread().interrupt();
//	            }
//	        }
//	    }
//
//	    @Override
//	    public void onTestSuccess(ITestResult result) {
//	        String scenarioName = Hooks.getScenarioName();
//	        TestPass("✅ Test passed successfully: "  + scenarioName);
//	        System.out.println("✅ Test passed: " + scenarioName);
//	    }
//
//	    @Override
//	    public void onTestFailure(ITestResult result) {
//	        String scenarioName = Hooks.getScenarioName();
//	        TestFail("❌ Test failed: " + scenarioName);
//	        System.out.println(" ❌ Test failed: " + scenarioName);
//	    }
//
//	    @Override
//	    public void onTestSkipped(ITestResult result) {
//	        String scenarioName = Hooks.getScenarioName();
//	        test.log(Status.SKIP, "Test Skipped: " + scenarioName);
//	        TestInfo("⏩ Test skipped: " + scenarioName);
//	        System.out.println("⏩ Test skipped: " + scenarioName);
//	    }
//
//	    @Override
//	    public void onFinish(ITestContext context) {
//	        finalizeReport();
//	        System.out.println("Test execution finished: " + context.getName());
//	    }
	
	@Override
	  public void onStart(ITestContext context) {
	      initializeExtentReports();
	      System.out.println("Test execution started: " + context.getName());
	  }

	  @Override
	  public void onTestStart(ITestResult result) {
	      String scenarioName = Hooks.getScenarioName(); // Fetch scenario safely
	if (scenarioName == null || scenarioName.equals("Unknown Scenario")) {
	          System.out.println("Warning: Scenario name is still 'Unknown Scenario'. Retrying...");
	          try {
	              Thread.sleep(200); // Small delay to allow hooks to initialize
	              scenarioName = Hooks.getScenarioName();
	          } catch (InterruptedException e) {
	              Thread.currentThread().interrupt();
	          }
	      }
	  }

	  @Override
	  public void onTestSuccess(ITestResult result) {
	      String scenarioName = Hooks.getScenarioName();
	      TestPass("✅ Test passed successfully: "  + scenarioName);
	      System.out.println("✅ Test passed: " + scenarioName);
	  }

	  @Override
	  public void onTestFailure(ITestResult result) {
	      String scenarioName = Hooks.getScenarioName();
	      TestFail("❌ Test failed: " + scenarioName);
	      System.out.println(" ❌ Test failed: " + scenarioName);
	  }

	  @Override
	  public void onTestSkipped(ITestResult result) {
	      String scenarioName = Hooks.getScenarioName();
	      getTest().log(Status.SKIP, "Test Skipped: " + scenarioName);
	      TestInfo("⏩ Test skipped: " + scenarioName);
	      System.out.println("⏩ Test skipped: " + scenarioName);
	  }

	  @Override
	  public void onFinish(ITestContext context) {
	      finalizeReport();
	      System.out.println("Test execution finished: " + context.getName());
	  }
}
