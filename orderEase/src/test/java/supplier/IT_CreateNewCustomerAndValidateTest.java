package supplier;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import orderEase.scm.ObjectRepository.CustomersPage;
import orderEase.scm.ObjectRepository.HomePage;
import orderEase.scm.genericUtility.BaseClass;
import orderEase.scm.genericUtility.FileUtility;
import orderEase.scm.genericUtility.JavaUtility;
import orderEase.scm.genericUtility.UtilityClassObject;
import orderEase.scm.genericUtility.WebDriverUtility;

@Listeners(orderEase.scm.genericUtility.ListenersClassImplementation.class)

public class IT_CreateNewCustomerAndValidateTest extends BaseClass {

	@Test(groups="smoke")
	public void toCreateNewCustomerAndValidateTest() throws Throwable {

		FileUtility fu = new FileUtility();
		WebDriverUtility wu = new WebDriverUtility();
		JavaUtility ju = new JavaUtility();

		

		HomePage hp = new HomePage(driver);
		hp.getCustomerBt().click();
		CustomersPage cp = new CustomersPage(driver);

		SearchContext shadowRoot = cp.getMenuIcon().getShadowRoot();
		WebElement menuElement = shadowRoot.findElement(By.cssSelector(".icon-inner"));
		wu.elementClickableUsingJs(driver, menuElement);

		cp.getAddCustomers().click();
		String expCustomerTitle = fu.toReadDataFromExcelFile("Customer", 1, 0) + ju.toGetRandom();
		cp.getCompanyName().sendKeys(expCustomerTitle);
		cp.getContactFirstName().sendKeys(fu.toReadDataFromExcelFile("Customer", 1, 1));
		cp.getContactLastName().sendKeys(fu.toReadDataFromExcelFile("Customer", 1, 2));
		cp.getContactEmail().sendKeys(fu.toReadDataFromExcelFile("Customer", 1, 3));
		cp.getContactPhone().sendKeys(fu.toReadDataFromExcelFile("Customer", 1, 4));
		wu.elementClickableUsingJs(driver, cp.getNextBt());

		wu.elementClickableUsingJs(driver, cp.getCountrydp());

		cp.getChoosecountry().click();

		wu.elementClickableUsingJs(driver, cp.getStatedp());

		wu.elementClickableUsingJs(driver, cp.getChooseState());

		wu.elementClickableUsingJs(driver, cp.getSubmitBt());
		Thread.sleep(3000);
		wu.elementClickableUsingJs(driver, hp.getCustomerBt());
	    WebElement customerel = driver.findElement(By.xpath("//ion-label[.='"+expCustomerTitle+"']"));
	    wu.toExplicitlyWaitTillElementIsVisible(driver,customerel );
	    Assert.assertEquals(customerel.isDisplayed(), true,"Customer not created Successfully");
	    UtilityClassObject.getTest().log(Status.PASS,"Customer created Successfully" );
		

	}
}