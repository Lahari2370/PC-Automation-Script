package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class SegmentLandingPageSD{
	TestContextSetup TestContext;
	public SegmentLandingPageSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("the user validate the column Names in Segment landing page")
	public void the_user_validate_the_column_names_in_segment_landing_page() throws InterruptedException {
		TestContext.getPageObjectManager().getSegmentLandingPage().ValidateSegmentLandingPageColumns();
	}

	@And("^the user search with SegmentName (.+) in search bar in segment landing page and click on Enter$")
	public void the_user_search_with_segment_name_segment_auto_in_search_bar_in_segment_landing_page_and_click_on_enter(String SegmentName) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentLandingPage().clickOnSearchIcon();
			TestContext.getPageObjectManager().getSegmentLandingPage().SearchWithSegmentNameInSearchBar(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while Searching with Segment Name"+e.getMessage());
			throw e;
		}
	}

	@And("^the user click on (.+) Segment Name in table$")
	public void the_user_click_on_segment_auto_segment_name_in_table(String SegmentName) throws Exception {
		
		try {
			TestContext.getPageObjectManager().getSegmentLandingPage().clickOnRequiredSegmentNameInSegmentLandingPage(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Segment Name"+e.getMessage());
			throw e;
		}
	}

	@And("I click on History button")
	public void i_click_on_history_button() throws InterruptedException {
		TestContext.getPageObjectManager().getSegmentLandingPage().clickOnHistoryOption();
	}

	@And("I click on search icon")
	public void i_click_on_search_icon() {

	}

	@And("I click on backword button")
	public void i_click_on_backword_button() {
		
	}
	@And("the user should navigate to segment landing page title {string}")
	public void the_user_should_navigate_to_segment_landing_page_title(String ExSegmentLandingpage) throws InterruptedException {
		String ActualSegmentLandingpage=TestContext.getPageObjectManager().getSegmentLandingPage().ValidateSegmentLandingPageScreen();
		if(ActualSegmentLandingpage.equals(ExSegmentLandingpage)) {
			System.out.println(
			        "PASS: Expected = " + ExSegmentLandingpage + ", Actual = " + ActualSegmentLandingpage);
		}
		else {
			System.out.println(
			        "FAIL: Expected = " + ExSegmentLandingpage + ", Actual = " + ActualSegmentLandingpage);
	    TestContext.softAssert.fail(
			        "Mismatch → Expected: " + ExSegmentLandingpage + ", Actual: " + ActualSegmentLandingpage);
		}
	}


//	@And("I should navigate back to segment landing page title {string}")
//	public void i_should_navigate_back_to_segment_landing_page_title(String landingPageTitle) {
//		TestContext.getPageObjectManager().getSegmentLandingPage().ValidateSegmentLandingPageScreen(landingPageTitle);
//	}
}
