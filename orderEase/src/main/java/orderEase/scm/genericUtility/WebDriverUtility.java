package orderEase.scm.genericUtility;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	public void toGetUrl(WebDriver driver,String url) {
		driver.get(url);
	}
	
	public void toMaximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void toRefreshPage(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	public void toWaitForElements(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
	}

	public void toExplicitlyWaitTillElementClickable(WebDriver driver,WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public WebElement toExplicitlyWaitTillElementIsVisible(WebDriver driver,WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void toMoveToElement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	
	public void toAcceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	public void toHandleDropdown(WebElement element,String vis_text) {
		Select sel = new Select(element);
		sel.selectByVisibleText(vis_text);
	}

	public void toScrollToElement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.scrollToElement(element).perform();
	}
	public void toScrollByAmount(WebDriver driver) {
		Actions act = new Actions(driver);
		act.scrollByAmount(0,500).perform();
	}
	
	public void elementClickableUsingJs(WebDriver driver,WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", element);
	}
	public void scrollUsingJs(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
	}
	public void scrollAndClick(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);

		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}
	
	public void toMoveByAmount(WebDriver driver) {
		Actions act = new Actions(driver);
		act.moveByOffset(0, 100).click().perform();
	}
	

	
	public void scrollUsingJs1(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}
}
