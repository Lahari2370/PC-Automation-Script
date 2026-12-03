package com.Qa.Pcat.Hooks;

import java.io.IOException;
import java.util.Collection;

import com.Qa.Pcat.TestBase.TestBase;
import com.Qa.Pcat.Utilities.ConfigurationUtilities;
import com.Qa.Pcat.Utilities.StepListener;
import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.plugin.event.Status;

public class Hooks extends TestBase{
	    private static ThreadLocal<Scenario> scenarioThreadLocal = new ThreadLocal<>();
	    private static volatile String latestScenarioName = "Unknown Scenario"; // Default value
	    private static volatile String latestTagName = "No Tag"; // Default value
	    public static volatile String latestUser = "Default User"; // Default user (modify as needed)
	    private TestContextSetup testcontext;
	    public Hooks(TestContextSetup testcontext) {
		this.testcontext=testcontext;
	}
   

    @Before
    public void beforeScenario(Scenario scenario) {
        scenarioThreadLocal.set(scenario);
        latestScenarioName = scenario.getName();
        // Extracting tags
        Collection<String> tags = scenario.getSourceTagNames();
        if (!tags.isEmpty()) {
            latestTagName = String.join(", ", tags); // Concatenating multiple tags if present
        }

        // Extracting user (Assuming a user tag format like @User:JohnDoe)
        for (String tag : tags) {
            if (tag.startsWith("@User:")) {
                latestUser = tag.replace("@User:", "").trim(); // Extract the user from tag
                break;
            }
        }
     
        System.out.println("📌 Tags: " + latestTagName);
        System.out.println("👤 User: " + latestUser);
        System.out.println("✅ Scenario initialized: " + latestScenarioName);
        createExtentTest(latestScenarioName, "✅ Scenario Description: "+latestScenarioName,latestTagName,ConfigurationUtilities.getProperty("User"));
        System.out.println(
          	  "\n████████╗███████╗███████╗████████╗\n" +
          	    "╚══██╔══╝██╔════╝██╔════╝╚══██╔══╝\n" +
          	    "   ██║   █████╗  ███████╗   ██║   \n" +
          	    "   ██║   ██╔══╝  ╚════██║   ██║   \n" +
          	    "   ██║   ███████╗███████║   ██║   \n" +
          	    "   ╚═╝   ╚══════╝╚══════╝   ╚═╝   \n" +
          	    "        EXECUTION STARTED         \n"
          	);
    }

    public static String getScenarioName() {
        Scenario scenario = scenarioThreadLocal.get();
        return (scenario != null) ? scenario.getName() : latestScenarioName;
    }

    public static Scenario getScenario() {
        return scenarioThreadLocal.get();
    }
    public static void setLatestUser(String user) {
        latestUser = user;
    }
    
    
    @AfterStep
    public void afterEachStep(Scenario scenario) throws IOException {

    	// Fetch current step name from StepListener
        String stepName = StepListener.getCurrentStep();

        // Fetch actual step execution result
        Status status = StepListener.getCurrentStepStatus();

        /*
         * If step failed → attach screenshot in RED
         * If step passed → attach screenshot in GREEN
         *
         * These methods already exist in TestBase
         */
        if (status == Status.FAILED) {

            // Uses your existing failed screenshot method
            TakeScreenshotforFailedstep(stepName, "image");

        } else {

            // Uses your existing passed screenshot method
            TakeScreenshot(stepName, "image");
        }
    }
    
    
    @After
    public void afterScenario() {
    	
    	  System.out.println("Scenario: " + latestScenarioName);
    	  System.out.println(
    	          "\n████████╗███████╗███████╗████████╗\n" +
    	            "╚══██╔══╝██╔════╝██╔════╝╚══██╔══╝\n" +
    	            "   ██║   █████╗  ███████╗   ██║   \n" +
    	            "   ██║   ██╔══╝  ╚════██║   ██║   \n" +
    	            "   ██║   ███████╗███████║   ██║   \n" +
    	            "   ╚═╝   ╚══════╝╚══════╝   ╚═╝   \n" +
    	            "        EXECUTION ENDED           \n"
    	        );
    	  testcontext.softAssert.assertAll();
    }
}



