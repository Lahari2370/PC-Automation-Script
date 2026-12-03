package com.Qa.Pcat.Utilities;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.google.common.io.Files;

import io.cucumber.core.internal.com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;

public class Commonutilities {

	/*
	 * public void JS_Scroll_Click(WebElement element) { JavascriptExecutor executor
	 * = (JavascriptExecutor) driver;
	 * executor.executeScript("arguments[0].scrollIntoView(true);", element);
	 * executor.executeScript("arguments[0].click();", element); }
	 * 
	 * // ElementClickableInterceptedException // Click(); --> Cilck() -->
	 * Javascript public void clickOnEle(WebElement element) { JavascriptExecutor js
	 * = (JavascriptExecutor) driver; js.executeScript("arguments[0].click()",
	 * element); }
	 * 
	 * public static String getSegmentName(String segmentName) {
	 * 
	 * if (segmentName == null || segmentName.trim().isEmpty()) {
	 * 
	 * if (TestDataStore.segmentNameWithDate == null) {
	 * 
	 * TestDataStore.segmentNameWithDate = appendCurrentDate("DefaultSegment"); }
	 * 
	 * } else {
	 * 
	 * TestDataStore.segmentNameWithDate = appendCurrentDate(segmentName); }
	 * 
	 * return TestDataStore.segmentNameWithDate; }
	 * 
	 * public static String getProductName(String productName) {
	 * 
	 * if (productName == null || productName.trim().isEmpty()) {
	 * 
	 * if (TestDataStore.productNameWithDate == null) {
	 * 
	 * TestDataStore.productNameWithDate = appendCurrentDate("DefaultProduct"); }
	 * 
	 * } else {
	 * 
	 * TestDataStore.productNameWithDate = appendCurrentDate(productName); }
	 * 
	 * return TestDataStore.productNameWithDate;
	 * 
	 * }
	 * 
	 * public static String getPromotionName(String promotionName) {
	 * 
	 * if (promotionName == null || promotionName.trim().isEmpty()) {
	 * 
	 * if (TestDataStore.promotionNameWithDate == null) {
	 * 
	 * TestDataStore.promotionNameWithDate = appendCurrentDate("DefaultPromotion");
	 * } } else { TestDataStore.promotionNameWithDate =
	 * appendCurrentDate(promotionName); }
	 * 
	 * return TestDataStore.promotionNameWithDate; }
	 * 
	 * public void sendKeysWithJavaScript(WebElement element, String value) { try {
	 * ((JavascriptExecutor)
	 * driver).executeScript("arguments[0].scrollIntoView(true);", element);
	 * ((JavascriptExecutor)
	 * driver).executeScript("arguments[0].value = arguments[1];", element, value);
	 * // Optionally trigger input/change event ((JavascriptExecutor) driver)
	 * .executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));"
	 * , element); } catch (JavascriptException jsEx) {
	 * System.out.println("JavaScript sendKeys failed: " + jsEx.getMessage()); } }
	 */

	public static void highlightElement(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Apply orange border with glow effect
		js.executeScript("arguments[0].setAttribute('style', " + "'border: 1px solid yellow !important; "
				+ "box-shadow: 0 0 10px orange !important;');", element);

		try {
			Thread.sleep(300); // Delay for screenshot to capture highlight
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	/*
	 * public void ScrollToView(WebElement element) { JavascriptExecutor executor =
	 * (JavascriptExecutor) driver;
	 * executor.executeScript("arguments[0].scrollIntoView();", element); }
	 */

	public void validateText(WebElement element, String ExpectedText) {
		Assert.assertTrue(element.isDisplayed());
		Assert.assertEquals(ExpectedText, element.getText());
	}

	/*
	 * public void ScrollTableHorizontal(WebElement element) { JavascriptExecutor
	 * executor = (JavascriptExecutor) driver;
	 * executor.executeScript("arguments[0].scrollLeft = arguments[1];", element,
	 * 500); }
	 */

	public void waitforMultipleElements(WebDriver driver, List<WebElement> elements) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfAllElements(elements));
	}

	public void Click_N_EnterData(WebElement element, String Value) {
		element.click();
		element.sendKeys(Value);
	}

	/*
	 * public void clickOnElement(By element) {
	 * executor.executeScript("arguments[0].click()", element); }
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}

	public void minimizeWindow(WebDriver driver) {
		driver.manage().window().minimize();
	}

	public void waitForThePage(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public void waitForElementToInvisible(WebDriver driver, WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}

	public void waitForTheElementToBeVisible(WebDriver driver, By ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.visibilityOfElementLocated(ele));
	}

	public void waitForTheElementToBeClickable(WebDriver driver, WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}

	public void handleDropdown(WebElement ele, String visibletext) {
		Select s = new Select(ele);
		ele.click();
		s.selectByVisibleText(visibletext);
	}

	public void handleDynamicDropdown(List<WebElement> element, String requiredText) {
		for (int i = 0; i < element.size(); i++) {
			String values = element.get(i).getText();
			if (values.contains(requiredText)) {
				element.get(i).click();
				break;
			}
		}
	}

	public void handleDynamicDropdownwithTyping(WebElement inputfield, List<WebElement> Suggestions,
			String requiredtext) throws InterruptedException {
		// Type character by character
		for (char c : requiredtext.toCharArray()) {
			inputfield.sendKeys(Character.toString(c));
			Thread.sleep(200);
		}
		// Wait briefly for suggestions to populate
		Thread.sleep(1000);

		// loop through suggestion and click the matching one
		for (WebElement option : Suggestions) {
			String text = option.getText().trim();
			if (text.contains(requiredtext)) {
				option.click();
				break;
			}
		}
	}

	/*
	 * public static String CaptureScreenShotBase64() throws IOException { try {
	 * Point pos = driver.manage().window().getPosition(); Dimension dim =
	 * driver.manage().window().getSize();
	 * 
	 * int x = pos.getX(); int y = pos.getY(); int width = dim.getWidth(); int
	 * height = dim.getHeight();
	 * 
	 * Rectangle browserRect = new Rectangle(x, y, width, height);
	 * 
	 * Robot robot = new Robot(); BufferedImage image =
	 * robot.createScreenCapture(browserRect);
	 * 
	 * ByteArrayOutputStream baos = new ByteArrayOutputStream();
	 * ImageIO.write(image, "png", baos);
	 * 
	 * return Base64.getEncoder().encodeToString(baos.toByteArray());
	 * 
	 * } catch (Exception e) { throw new IOException("Failed to capture screenshot",
	 * e); } }
	 */
	public static void ScreenCapture(String details, String Image) {
		String greenText = "<span style='color:green;'>" + details + "</span>";
	}

	/*
	 * public Set<String> validateAndReturnStaticDropdownValues(WebElement element)
	 * { WebElement element=driver.find SortedSet<String> dropdownSet = new
	 * TreeSet<>(); boolean hasDuplicates = false; Select s = new Select(element);
	 * List<WebElement> dropdownvalues = s.getOptions(); for (WebElement option :
	 * dropdownvalues) { String value = option.getText().trim(); // Try to add to
	 * the set. If it already exists, Set.add() returns false. if
	 * (!dropdownSet.add(value)) {
	 * System.err.println("❌ Duplicate found in dropdown: " + value); hasDuplicates
	 * = true; } } if (hasDuplicates) { throw new
	 * RuntimeException("Dropdown contains duplicate values."); } else {
	 * System.out.println("✅ No duplicates found in dropdown."); }
	 * 
	 * return dropdownSet; }
	 */
	public ArrayList fetchJsonValues(String keyName, String filePath) {
		ArrayList values = new ArrayList();
		try {
			ObjectMapper mapper = new ObjectMapper();
			File file = new File(filePath);
			JsonNode root = mapper.readTree(file);
			JsonNode arrayNode = root.path(keyName);

			if (arrayNode.isArray()) {
				for (JsonNode node : arrayNode) {
					values.add(node.asText().trim());
				}
			} else {
				System.err.println("JSON key not found or not an array: " + keyName);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to read JSON data.");
		}

		return values;

	}

	public static String appendCurrentDate(String baseName) {
		String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
		return baseName + "_" + date;
	}

	public void handleDropdown(WebElement ele, int index) {
		Select s = new Select(ele);
		s.selectByIndex(index);
	}

	public void handleDropdown(String value, WebElement ele) {
		Select s = new Select(ele);
		s.selectByVisibleText(value);
	}

	public void mouseHover(WebDriver driver, WebElement ele) {
		Actions act = new Actions(driver);
		act.moveToElement(ele).perform();
	}

	public void rightClick(WebDriver driver) {
		Actions act = new Actions(driver);
		act.contextClick().perform();
	}

	public void doubleClick(WebDriver driver) {
		Actions act = new Actions(driver);
		act.doubleClick().perform();
	}

	public void rightClickOnElement(WebDriver driver, WebElement ele) {
		Actions act = new Actions(driver);
		act.contextClick(ele).perform();
	}

	public void doubleClickOnElement(WebDriver driver, WebElement ele) {
		Actions act = new Actions(driver);
		act.doubleClick(ele).perform();
	}

	public void dragAndDropElement(WebDriver driver, WebElement src, WebElement target) {
		Actions act = new Actions(driver);
		act.dragAndDrop(src, target).perform();
	}

	public void dragAndDropBy(WebDriver driver, WebElement src, int x, int y) {
		Actions act = new Actions(driver);
		act.dragAndDropBy(src, x, y).perform();
	}

	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	public void dismissAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}

	public String getAlertText(WebDriver driver) {
		return driver.switchTo().alert().getText();
	}

	public void handleFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	public void handleFrame(WebDriver driver, String nameOrId) {
		driver.switchTo().frame(nameOrId);
	}

	public void handleFrame(WebDriver driver, WebElement ele) {
		driver.switchTo().frame(ele);
	}

	public void switchToParentFrame(WebDriver driver) {
		driver.switchTo().parentFrame();
	}

	public void switchToDefaultContent(WebDriver driver) {
		driver.switchTo().defaultContent();
	}

	public void switchToWindow(WebDriver driver, String partialWinTitle) {
		Set<String> winIds = driver.getWindowHandles();
		for (String win : winIds) {
			String winTitle = driver.switchTo().window(win).getTitle();
			if (winTitle.contains(partialWinTitle)) {
				break;
			}
		}
	}

	public String takeScreenShot(WebDriver driver, String screenShotName) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\screenShots\\" + screenShotName + ".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath();
	}

	/*
	 * public void scrollingOperation(WebElement element) {
	 * executor.executeScript("arguments[0].scrollIntoView(true);", element); }
	 */

	public void javaScrpitExe(WebDriver driver, String script, WebElement ele) {
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript(script, ele);
	}

	public void robotClassKeyPress(int keys) throws AWTException {
		Robot r = new Robot();
		// r.keyPress(KeyEvent.VK_UP);
		r.keyPress(keys);
	}

	public void robotClassKeyRelease(int keys) throws AWTException {
		Robot r = new Robot();
		// r.keyPress(KeyEvent.VK_UP);
		r.keyPress(keys);
	}

	public List<String> getDropdownValues(WebElement dropdownElement) {
		Select select = new Select(dropdownElement);
		List<WebElement> options = select.getOptions();

		List<String> values = new ArrayList<String>();
		for (WebElement option : options) {
			values.add(option.getText().trim());
		}
		return values;
	}

}
