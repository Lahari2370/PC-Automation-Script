package com.Qa.Pcat.Stepdefinition;

import com.Qa.Pcat.Utilities.TestContextSetup;

import io.cucumber.java.en.And;

public class SegmentHistoryLandingScreenSD {
	TestContextSetup TestContext;
	public SegmentHistoryLandingScreenSD(TestContextSetup TestContext) {
		this.TestContext=TestContext;
	}

	@And("^the user search with SegmentName (.+) in search bar in segment history landing page and click on Enter$")
	public void the_user_search_with_segment_name_segment_name_in_search_bar_in_segment_history_landing_page_and_click_on_enter(String SegmentName) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentHistoryLandingPage().clickOnSearchIcon();
			TestContext.getPageObjectManager().getSegmentHistoryLandingPage().SearchWithSegmentNameInSearchBarInHistoryPage(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while searching Segment in History landing Page"+e.getMessage());
			throw e;
		}
	}

	@And("^the user click on (.+) Segment Name in table in segment history landing page$")
	public void the_user_click_on_segment_name_segment_name_in_table_in_segment_history_landing_page(String SegmentName) throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentHistoryLandingPage().clickOnRequiredSegmentNameInSegmentHistoryPage(SegmentName);
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Segment Name"+e.getMessage());
			throw e;
		}
	}

	@And("the user validate the column Names in History landing page")
	public void the_user_validate_the_column_names_in_history_landing_page() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentHistoryLandingPage().validateSegmentHistoryLandigPageColumnNames();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while validating Column Name in History Landing page"+e.getMessage());
			throw e;
		}
	}
	
	@And("the user click on search icon")
	public void the_user_click_on_search_icon() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentHistoryLandingPage().clickOnSearchIcon();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while clicking on Search Icon"+e.getMessage());
			throw e;
		}
	}
	@And("the user click on History button")
	public void the_user_click_on_history_button() throws Exception {
		try {
			TestContext.getPageObjectManager().getSegmentHistoryLandingPage().clickOnHistoryButtonSegment();
		}catch(Exception e)
		{
			TestContext.testbase.TestFail("Error while History Button for Segment History"+e.getMessage());
			throw e;
		}
	}
}
