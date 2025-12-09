package supplier;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import orderEase.scm.ObjectRepository.CustomersPage;
import orderEase.scm.ObjectRepository.HomePage;
import orderEase.scm.ObjectRepository.OrdersPage;
import orderEase.scm.genericUtility.BaseClass;
import orderEase.scm.genericUtility.FileUtility;
import orderEase.scm.genericUtility.JavaUtility;
import orderEase.scm.genericUtility.UtilityClassObject;
import orderEase.scm.genericUtility.WebDriverUtility;

@Listeners(orderEase.scm.genericUtility.ListenersClassImplementation.class)

public class IT_Customer_To_OrdersTest extends BaseClass {
	
	@Test(groups="smoke")
	public void toCustomer_To_OrdersTest() throws Throwable {
	
	FileUtility fu = new FileUtility();
	WebDriverUtility wu = new WebDriverUtility();
    JavaUtility ju = new JavaUtility();

    
   
    HomePage hp = new HomePage(driver);
    hp.getCustomerBt().click();
    CustomersPage cp =new CustomersPage(driver);
    
    WebElement customerel = driver.findElement(By.xpath("//ion-label[contains(.,'"+fu.toReadDataFromExcelFile("Order", 1, 0)+"')]/following-sibling::div/ion-button[.='Order']"));
    customerel.click();
   
    
    OrdersPage op = new OrdersPage(driver);
    
    wu.elementClickableUsingJs(driver,op.getQtyTx());
    op.getQtyTx().sendKeys("10");
    wu.toMoveByAmount(driver);
    wu.elementClickableUsingJs(driver,op.getOrderImg());
    wu.elementClickableUsingJs(driver, op.getSubmitBt());
    String exporderTitle = fu.toReadDataFromExcelFile("Order", 1, 1)+ju.toGetRandom();
    op.getorderNameTx().sendKeys(exporderTitle);
    wu.elementClickableUsingJs(driver, op.getContinueBt());
    wu.elementClickableUsingJs(driver, op.getshippingSubmitBt());
    Thread.sleep(3000);
    wu.toExplicitlyWaitTillElementIsVisible(driver, op.getsubmitAlertBt()).click();
    Thread.sleep(3000);
    hp.getOrdersBt().click();
    wu.toRefreshPage(driver);
    Thread.sleep(3000);
    wu.toRefreshPage(driver);
    Thread.sleep(3000);
    WebElement orderel =driver.findElement(By.xpath("//div[.='"+exporderTitle+"']"));
    Assert.assertEquals(orderel.isDisplayed(), true,"Order not Placed successfully");
    UtilityClassObject.getTest().log(Status.PASS,"Order Placed successfully" );
	}
}
