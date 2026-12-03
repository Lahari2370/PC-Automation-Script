package com.Qa.Pcat.Hooks;

import java.util.Collection;

import com.Qa.Pcat.TestBase.TestBase;
import com.Qa.Pcat.Utilities.ConfigurationUtilities;
import com.Qa.Pcat.Utilities.EnhancedPdfReportManager;
import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends TestBase{
//	    private static ThreadLocal<Scenario> scenarioThreadLocal = new ThreadLocal<>();
//	    private static volatile String latestScenarioName = "Unknown Scenario"; // Default value
//	    private static volatile String latestTagName = "No Tag"; // Default value
//	    public static volatile String latestUser = "Default User"; // Default user (modify as needed)
//	    private TestContextSetup testcontext;
//	    public Hooks(TestContextSetup testcontext) {
//		this.testcontext=testcontext;
//	}
//   
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        scenarioThreadLocal.set(scenario);
//        latestScenarioName = scenario.getName();
//        // Extracting tags
//        Collection<String> tags = scenario.getSourceTagNames();
//        if (!tags.isEmpty()) {
//            latestTagName = String.join(", ", tags); // Concatenating multiple tags if present
//        }
//
//        // Extracting user (Assuming a user tag format like @User:JohnDoe)
//        for (String tag : tags) {
//            if (tag.startsWith("@User:")) {
//                latestUser = tag.replace("@User:", "").trim(); // Extract the user from tag
//                break;
//            }
//        }
//     
//        System.out.println("📌 Tags: " + latestTagName);
//        System.out.println("👤 User: " + latestUser);
//        System.out.println("✅ Scenario initialized: " + latestScenarioName);
//        createExtentTest(latestScenarioName, "✅ Scenario Description: "+latestScenarioName,latestTagName,ConfigurationUtilities.getProperty("User"));
//        System.out.println(
//          	  "\n████████╗███████╗███████╗████████╗\n" +
//          	    "╚══██╔══╝██╔════╝██╔════╝╚══██╔══╝\n" +
//          	    "   ██║   █████╗  ███████╗   ██║   \n" +
//          	    "   ██║   ██╔══╝  ╚════██║   ██║   \n" +
//          	    "   ██║   ███████╗███████║   ██║   \n" +
//          	    "   ╚═╝   ╚══════╝╚══════╝   ╚═╝   \n" +
//          	    "        EXECUTION STARTED         \n"
//          	);
//    }
//
//    public static String getScenarioName() {
//        Scenario scenario = scenarioThreadLocal.get();
//        return (scenario != null) ? scenario.getName() : latestScenarioName;
//    }
//
//    public static Scenario getScenario() {
//        return scenarioThreadLocal.get();
//    }
//    public static void setLatestUser(String user) {
//        latestUser = user;
//    }
//    
//    
//    @AfterStep
//    public void afterEachStep(Scenario scenario) throws IOException {
//
//    	// Fetch current step name from StepListener
//        String stepName = StepListener.getCurrentStep();
//
//        // Fetch actual step execution result
//        Status status = StepListener.getCurrentStepStatus();
//
//        /*
//         * If step failed → attach screenshot in RED
//         * If step passed → attach screenshot in GREEN
//         *
//         * These methods already exist in TestBase
//         */
//        if (status == Status.FAILED) {
//
//            // Uses your existing failed screenshot method
//            TakeScreenshotforFailedstep(stepName, "image");
//
//        } else {
//
//            // Uses your existing passed screenshot method
//            TakeScreenshot(stepName, "image");
//        }
//    }
//    
//    
//    @After
//    public void afterScenario() {
//    	
//    	  System.out.println("Scenario: " + latestScenarioName);
//    	  System.out.println(
//    	          "\n████████╗███████╗███████╗████████╗\n" +
//    	            "╚══██╔══╝██╔════╝██╔════╝╚══██╔══╝\n" +
//    	            "   ██║   █████╗  ███████╗   ██║   \n" +
//    	            "   ██║   ██╔══╝  ╚════██║   ██║   \n" +
//    	            "   ██║   ███████╗███████║   ██║   \n" +
//    	            "   ╚═╝   ╚══════╝╚══════╝   ╚═╝   \n" +
//    	            "        EXECUTION ENDED           \n"
//    	        );
//    	  testcontext.softAssert.assertAll();
//    }
	
	  private static ThreadLocal<Scenario> scenarioThreadLocal = new ThreadLocal<>();
      private static ThreadLocal<Long> scenarioStartTime = new ThreadLocal<>();
      //private static volatile String latestScenarioName = "Unknown Scenario"; // Default value
      //private static volatile String latestTagName = "No Tag"; // Default value
      //public static volatile String latestUser = "Default User"; // Default user (modify as needed)
      private static ThreadLocal<String> scenarioNameThreadLocal = new ThreadLocal<>();
      private static ThreadLocal<String> tagNameThreadLocal = new ThreadLocal<>();
      private static ThreadLocal<String> userThreadLocal = new ThreadLocal<>();
      private TestContextSetup testcontext;
      public Hooks(TestContextSetup testcontext) {
     this.testcontext=testcontext;
  }


  @Before
  public void beforeScenario(Scenario scenario) throws Exception {
      scenarioThreadLocal.set(scenario);
      scenarioStartTime.set(System.currentTimeMillis());
      //Scneario Name
      scenarioNameThreadLocal.set(scenario.getName());

      // Extracting tags
      // Extract tags
      Collection<String> tags = scenario.getSourceTagNames();
      String tagName = tags.isEmpty() ? "No Tag" : String.join(", ", tags);
      tagNameThreadLocal.set(tagName);

      // Extract user from tags
      String user = "Default User"; // fallback
      for (String tag : tags) {
          if (tag.startsWith("@User:")) {
              user = tag.replace("@User:", "").trim();
              break;
          }
      }
      userThreadLocal.set(user);

      //Fetching the browser, Environment, latestTagname, LatestUser
      EnhancedPdfReportManager.setScenarioMeta(
              ConfigurationUtilities.getProperty("browser"),
              ConfigurationUtilities.getProperty("Environment"),
              tagName,
              user
      );

//      // Extracting user (Assuming a user tag format like @User:JohnDoe)
//      for (String tag : tags) {
//          if (tag.startsWith("@User:")) {
//              latestUser = tag.replace("@User:", "").trim(); // Extract the user from tag
//              break;
//          }
//      }

      System.out.println("📌 Tags: " + tagName);
      System.out.println("👤 User: " + user);
      System.out.println("✅ Scenario initialized: " + scenario.getName());
      createExtentTest(scenario.getName(), "✅ Scenario Description: "+scenario.getName(),tagName,ConfigurationUtilities.getProperty("User"));
      testcontext.getPageObjectManager().getLoginPage().launchBrowser();
      testcontext.getPageObjectManager().getLoginPage().openURL();
      testcontext.getPageObjectManager().getLoginPage().Login();
      testcontext.getPageObjectManager().getLoginPage().clickOnLoginButton();
      System.out.println(
                      "███████╗███████╗██╗     ███████╗███╗   ██╗██╗██╗   ██╗███╗   ███╗\n" +
                      "██╔════╝██╔════╝██║     ██╔════╝████╗  ██║██║██║   ██║████╗ ████║\n" +
                      "███████╗█████╗  ██║     █████╗  ██╔██╗ ██║██║██║   ██║██╔████╔██║\n" +
                      "╚════██║██╔══╝  ██║     ██╔══╝  ██║╚██╗██║██║██║   ██║██║╚██╔╝██║\n" +
                      "███████║███████╗███████╗███████╗██║ ╚████║██║╚██████╔╝██║ ╚═╝ ██║\n" +
                      "╚══════╝╚══════╝╚══════╝╚══════╝╚═╝  ╚═══╝╚═╝ ╚═════╝ ╚═╝     ╚═╝\n"
      );
      System.out.println("===========  AUTOMATION EXECUTION STARTED  	===========");
  }

  public static String getScenarioName() {
      return scenarioNameThreadLocal.get();	
  }

  public static String getTagName() {
      return tagNameThreadLocal.get();
  }

  public static String getLatestUser() {
      return userThreadLocal.get();
  }

  public static Scenario getScenario() {
      return scenarioThreadLocal.get();
  }

  public static void setLatestUser(String user) {
      userThreadLocal.set(user);
  }

  @After
  public void afterScenario() throws InterruptedException {
          String scenarioName=getScenarioName();
          System.out.println("Scenario: " + scenarioName);

      // Calculate duration
      long durationMs = System.currentTimeMillis() - scenarioStartTime.get();
      long minutes = durationMs / 60000;
      long seconds = (durationMs % 60000) / 1000;
      String durationText = minutes + " min " + seconds + " sec";

      // Generate PDF with duration
      String pdfPath = EnhancedPdfReportManager.generatePdf(scenarioName, durationText);

      // Attach clickable PDF link (relative path) in Spark report
      if (pdfPath != null && !pdfPath.isEmpty() && TestBase.getTest() != null) {
          String pdfRelativePath = "./PdfReports/" + new java.io.File(pdfPath).getName();
          TestBase.getTest().info("Download PDF Report: <a href='" + pdfRelativePath + "' target='_blank'>Click Here</a>");
      }
        System.out.println("Scenario: " + scenarioName);
      testcontext.getPageObjectManager().getHomePage().logoutAction();
      TestBase.quitDriver();
      System.out.println(
                      "███████╗███████╗██╗     ███████╗███╗   ██╗██╗██╗   ██╗███╗   ███╗\n" +
                      "██╔════╝██╔════╝██║     ██╔════╝████╗  ██║██║██║   ██║████╗ ████║\n" +
                      "███████╗█████╗  ██║     █████╗  ██╔██╗ ██║██║██║   ██║██╔████╔██║\n" +
                      "╚════██║██╔══╝  ██║     ██╔══╝  ██║╚██╗██║██║██║   ██║██║╚██╔╝██║\n" +
                      "███████║███████╗███████╗███████╗██║ ╚████║██║╚██████╔╝██║ ╚═╝ ██║\n" +
                      "╚══════╝╚══════╝╚══════╝╚══════╝╚═╝  ╚═══╝╚═╝ ╚═════╝ ╚═╝     ╚═╝\n"
      );
      System.out.println("=========== AUTOMATION EXECUTION END ===========");
        testcontext.softAssert.assertAll();
      // Clean up ThreadLocal after scenario
      scenarioThreadLocal.remove();
      scenarioStartTime.remove();
      scenarioNameThreadLocal.remove();
      tagNameThreadLocal.remove();
      userThreadLocal.remove();
  }
}



