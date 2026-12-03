package com.Qa.Pcat.pageobjectfiles;

import org.openqa.selenium.WebDriver;

import com.Qa.Pcat.Utilities.ReusableMethods;
import com.Qa.Pcat.Utilities.TestContextSetup;

public class POManager {
	
	public WebDriver driver;
	public ReusableMethods reusableMethods;
	public LoginPage loginpage; 
	public HomePage homepage;  
	public TestContextSetup testcontext;
	
	//Segment Reference
	public SegmentDetailsPage segmentdetailspage;
	public SegmentDependenciesPage segmentdependenciespage;
	public SegmentLandingPage segmentlandingpage;
	public SegmentReviewAndSubmitPage segmentreviewsubmitpage;
	public SegmentLandingDetailsPage segmentlandingdetailspage;
	public SegmentApprovalPage segmentapprovalpage;
	public SegmentGetApprovalPage segmentgetapprovalpage;
	public SegmentHistoryLandingPage segmenthistorylandingpage;
	public SegmentHistoryLandingDetailsPage segmenthistorylandingdetailspage;
	
	//Delete Flow Reference
	public DeleteSegment deleteSegment;
	public DeleteProduct deleteProduct;
	public DeletePromotion deletePromotion;
	
	
	//Product reference
	public ProductApprovalPage productapprovalpage;
	public ProductDetailsPage productdetailspage;
	public ProductGetApprovalsPage productgetapprovalpage;
	public ProductHistoryLandingPage producthistorylandingpage;
	public ProductHistoryLandingDetailsPage producthistorylandingdetailspage;
	public ProductLandingPage productlandingpage;
	public ProductLandingDetailsPage productlandingdetailspage;
	public ProductPricingPage productpricingpage;
	public ProductRelatedPage productrelatedpage;
	public ProductsAvailabilityPage productavailabilitypage;
	public ProductWebsiteUIPage productwebsiteuipage;
	public ProductReviewAndSubmitPage productreviewsubmitpage;
	
	//Promotion reference
	public PromotionDetailsPage promotiondetailspage;
	public PromotionAppliesToPage promotionappliestopage;
	public PromotionApprovalPage promotionapprovalpage;
	public PromotionDataOverridePage promotiondataoverridepage;
	public PromotionDependenciesPage promotiondependenciespage;
	public PromotionGetApprovalPage promotiongetapprovalpage;
	public PromotionHistoryLandingPage promotionhistorylandingpage;
	public PromotionHistoryLandingDetailsPage promotionhistorylandingdetailspage;
	public PromotionLandingDetailsPage promotionlandingdetailspage;
	public PromotionLandingPage promotionlandingpage;
	public PromotionSegmentsPage promotionsegmentspage;
	public PromotionsReviewAndSubmitPage promotionreviewsubmitpage;
	
	public POManager(WebDriver driver, ReusableMethods reusableMethods, TestContextSetup testcontext) {
		this.driver = driver;
		this.reusableMethods=reusableMethods;
		this.testcontext=testcontext;
	}

	public LoginPage getLoginPage()
	{
		if(loginpage ==null)
		{
			loginpage=new LoginPage(driver, reusableMethods,testcontext);
		}
		return loginpage;
	}
	
	public HomePage getHomePage() {
		if (homepage == null)
			homepage = new HomePage(driver, reusableMethods,testcontext);
		return homepage;
	}
	
	/*   **********************************Passing driver into different Segment page object files****************************************************    */
	public SegmentDetailsPage getSegmentDetailsPage() {
		if (segmentdetailspage == null)
			segmentdetailspage = new SegmentDetailsPage(driver, reusableMethods,testcontext);
		return segmentdetailspage;
	}

	public SegmentDependenciesPage getSegmentDependenciesPage() {
		if (segmentdependenciespage == null)
			segmentdependenciespage = new SegmentDependenciesPage(driver, reusableMethods,testcontext);
		return segmentdependenciespage;
	}

	public SegmentLandingPage getSegmentLandingPage() {
		if (segmentlandingpage == null)
			segmentlandingpage = new SegmentLandingPage(driver, reusableMethods,testcontext);
		return segmentlandingpage;
	}

	public SegmentLandingDetailsPage getSegmentLandingDetailsPage() {
		if (segmentlandingdetailspage == null)
			segmentlandingdetailspage = new SegmentLandingDetailsPage(driver, reusableMethods,testcontext);
		return segmentlandingdetailspage;
	}

	public SegmentReviewAndSubmitPage getSegmentReviewAndSubmitPage() {
		if (segmentreviewsubmitpage == null)
			segmentreviewsubmitpage = new SegmentReviewAndSubmitPage(driver, reusableMethods,testcontext);
		return segmentreviewsubmitpage;
	}

	public SegmentApprovalPage getSegmentApprovalPage() {
		if (segmentapprovalpage == null)
			segmentapprovalpage = new SegmentApprovalPage(driver, reusableMethods,testcontext);
		return segmentapprovalpage;
	}

	public SegmentGetApprovalPage getSegmentGetApprovalPage() {
		if (segmentgetapprovalpage == null)
			segmentgetapprovalpage = new SegmentGetApprovalPage(driver, reusableMethods,testcontext);
		return segmentgetapprovalpage;
	}

	public SegmentHistoryLandingPage getSegmentHistoryLandingPage() {
		if (segmenthistorylandingpage == null)
			segmenthistorylandingpage = new SegmentHistoryLandingPage(driver, reusableMethods,testcontext);
		return segmenthistorylandingpage;
	}

	public SegmentHistoryLandingDetailsPage getSegmentHistoryLandingDetailsPage() {
		if (segmenthistorylandingdetailspage == null)
			segmenthistorylandingdetailspage = new SegmentHistoryLandingDetailsPage(driver, reusableMethods,testcontext);
		return segmenthistorylandingdetailspage;
	}

	/*   **********************************Passing driver into different Product page object files****************************************************    */
	public ProductDetailsPage getProductDetailsPage()
	{
		if (productdetailspage == null)
			productdetailspage = new ProductDetailsPage(driver, reusableMethods,testcontext);
		return productdetailspage;
	}
	
	public ProductGetApprovalsPage getProductGetApprovalPage()
	{
		if (productgetapprovalpage == null)
			productgetapprovalpage = new ProductGetApprovalsPage(driver, reusableMethods,testcontext);
		return productgetapprovalpage;
	}
	public ProductApprovalPage getProductApprovalPage()
	{
		if(productapprovalpage==null) productapprovalpage=new ProductApprovalPage(driver, reusableMethods,testcontext);
		return productapprovalpage;
	}
	public ProductHistoryLandingDetailsPage getProductHistoryLandingDetailsPage()
	{
		if(producthistorylandingdetailspage==null) producthistorylandingdetailspage=new ProductHistoryLandingDetailsPage(driver, reusableMethods,testcontext);
		return producthistorylandingdetailspage;
	}
	
	public ProductHistoryLandingPage getProductHistoryLandingPage()
	{
		if(producthistorylandingpage==null) producthistorylandingpage=new ProductHistoryLandingPage(driver, reusableMethods,testcontext);
		return producthistorylandingpage;
	}
	
	public ProductLandingDetailsPage getProductLandingDetailsPage()
	{
		if(productlandingdetailspage==null) productlandingdetailspage=new ProductLandingDetailsPage(driver, reusableMethods,testcontext);
		return productlandingdetailspage;
	}
	
	public ProductLandingPage getProductLandingPage()
	{
		if(productlandingpage==null) productlandingpage=new ProductLandingPage(driver, reusableMethods,testcontext);
		return productlandingpage;
	}
	
	public ProductPricingPage getProductPricingPage()
	{
		if(productpricingpage==null) productpricingpage=new ProductPricingPage(driver, reusableMethods,testcontext);
		return productpricingpage;
	}
	public ProductsAvailabilityPage getProductsAvailabilityPage()
	{
		if(productavailabilitypage==null) productavailabilitypage=new ProductsAvailabilityPage(driver, reusableMethods,testcontext);
		return productavailabilitypage;
	}
	public ProductReviewAndSubmitPage getProductReviewAndSubmitPage()
	{
		if(productreviewsubmitpage==null) productreviewsubmitpage=new ProductReviewAndSubmitPage(driver, reusableMethods,testcontext);
		return productreviewsubmitpage;
	}
	public ProductWebsiteUIPage getProductWebsiteUIPage()
	{
		if(productwebsiteuipage==null) productwebsiteuipage=new ProductWebsiteUIPage(driver, reusableMethods,testcontext);
		return productwebsiteuipage;
	}
	public ProductRelatedPage getProductRelatedPage()
	{
		if(productrelatedpage==null) productrelatedpage=new ProductRelatedPage(driver, reusableMethods,testcontext);
		return productrelatedpage;
	}
	
	/*   **********************************Passing driver into different Promotion page object files****************************************************    */
	public PromotionDetailsPage getPromotionDetailsPage()
	{
		if(promotiondetailspage==null) promotiondetailspage=new PromotionDetailsPage(driver, reusableMethods,testcontext);
		return promotiondetailspage;
	}
	public PromotionAppliesToPage getPromotionAppliesToPage()
	{
		if(promotionappliestopage==null) promotionappliestopage=new PromotionAppliesToPage(driver, reusableMethods,testcontext);
		return promotionappliestopage;
	}
	public PromotionApprovalPage getPromotionApprovalPage()
	{
		if(promotionapprovalpage==null) promotionapprovalpage=new PromotionApprovalPage(driver, reusableMethods,testcontext);
		return promotionapprovalpage;
	}
	public PromotionDataOverridePage getPromotionDataOverridePage()
	{
		if(promotiondataoverridepage==null) promotiondataoverridepage=new PromotionDataOverridePage(driver, reusableMethods,testcontext);
		return promotiondataoverridepage;
	}
	public PromotionDependenciesPage getPromotionDependenciesPage()
	{
		if(promotiondependenciespage==null) promotiondependenciespage=new PromotionDependenciesPage(driver, reusableMethods,testcontext);
		return promotiondependenciespage;
	}
	public PromotionGetApprovalPage getPromotionGetApprovalPage()
	{
		if(promotiongetapprovalpage==null) promotiongetapprovalpage=new PromotionGetApprovalPage(driver, reusableMethods,testcontext);
		return promotiongetapprovalpage;
	}
	public PromotionHistoryLandingDetailsPage getPromotionHistoryLandingDetailsPage()
	{
		if(promotionhistorylandingdetailspage==null) promotionhistorylandingdetailspage=new PromotionHistoryLandingDetailsPage(driver, reusableMethods,testcontext);
		return promotionhistorylandingdetailspage;
	}
	public PromotionHistoryLandingPage getPromotionHistoryLandingPage()
	{
		if(promotionhistorylandingpage==null) promotionhistorylandingpage=new PromotionHistoryLandingPage(driver, reusableMethods,testcontext);
		return promotionhistorylandingpage;
	}
	
	public PromotionLandingPage getPromotionLandingPage()
	{
		if(promotionlandingpage==null) promotionlandingpage=new PromotionLandingPage(driver, reusableMethods,testcontext);
		return promotionlandingpage;	
	}
	
	public PromotionLandingDetailsPage getPromotionLandingDetailsPage()
	{
		if(promotionlandingdetailspage==null) promotionlandingdetailspage=new PromotionLandingDetailsPage(driver, reusableMethods,testcontext);
		return promotionlandingdetailspage;	
	}
	
	public PromotionSegmentsPage getPromotionSegmentsPage()
	{
		if(promotionsegmentspage==null) promotionsegmentspage=new PromotionSegmentsPage(driver, reusableMethods,testcontext);
		return promotionsegmentspage;	
	}
	public PromotionsReviewAndSubmitPage getPromotionsReviewAndSubmitPage()
	{
		if(promotionreviewsubmitpage==null) promotionreviewsubmitpage=new PromotionsReviewAndSubmitPage(driver, reusableMethods,testcontext);
		return promotionreviewsubmitpage;
	}
	
	public DeleteSegment getDeleteSegment() {
		if(deleteSegment==null) deleteSegment=new DeleteSegment(driver, reusableMethods,testcontext);
		return deleteSegment;	
	}
	
	public DeleteProduct getDeleteProduct() {
		if(deleteProduct==null) deleteProduct=new DeleteProduct(driver, reusableMethods,testcontext);
		return deleteProduct;
	}
	public DeletePromotion getDeletePromotion() {
		if(deletePromotion==null) deletePromotion=new DeletePromotion(driver, reusableMethods,testcontext);
		return deletePromotion;
	}

}
