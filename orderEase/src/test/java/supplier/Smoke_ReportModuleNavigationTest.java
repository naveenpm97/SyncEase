package supplier;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import orderEase.scm.ObjectRepository.HomePage;
import orderEase.scm.genericUtility.BaseClass;
import orderEase.scm.genericUtility.UtilityClassObject;
import orderEase.scm.genericUtility.WebDriverUtility;


@Listeners(orderEase.scm.genericUtility.ListenersClassImplementation.class)
public class Smoke_ReportModuleNavigationTest extends BaseClass {

	@Test(groups={"smoke","regression"})
	public void toSmoke_ReportModuleNavigationTest() throws InterruptedException {
		WebDriverUtility wu = new WebDriverUtility();
		HomePage hp = new HomePage(driver);
		wu.toExplicitlyWaitTillElementIsVisible(driver, hp.getReportsBt()).click();
		wu.toExplicitlyWaitTillElementIsVisible(driver, hp.getreportFont());
		Assert.assertEquals(hp.getreportFont().isDisplayed(), true,"Reports module Navigation was not successfull");
		UtilityClassObject.getTest().log(Status.PASS,"Reports module Navigation is successfully" );
		
		
	}

}
