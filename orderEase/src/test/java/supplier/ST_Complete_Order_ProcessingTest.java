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
import orderEase.scm.ObjectRepository.ShipmentPage;
import orderEase.scm.genericUtility.BaseClass;
import orderEase.scm.genericUtility.FileUtility;
import orderEase.scm.genericUtility.JavaUtility;
import orderEase.scm.genericUtility.UtilityClassObject;
import orderEase.scm.genericUtility.WebDriverUtility;

@Listeners(orderEase.scm.genericUtility.ListenersClassImplementation.class)

public class ST_Complete_Order_ProcessingTest extends BaseClass {
	
	@Test(groups={"regression"})
	public void Complete_Order_ProcessingTest() throws Throwable {
		
		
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
		    wu.toExplicitlyWaitTillElementIsVisible(driver, hp.getOrdersBt()).click();
		    wu.toRefreshPage(driver);
		    Thread.sleep(3000);
		    wu.toRefreshPage(driver);
		    Thread.sleep(5000);
		    WebElement orderel =driver.findElement(By.xpath("//div[.='"+exporderTitle+"']/ancestor::ion-col/following-sibling::ion-col/ion-button[.=' Process ']"));
		    wu.toExplicitlyWaitTillElementIsVisible(driver, orderel).click();
		    op.getreviewQtyTx().sendKeys(fu.toReadDataFromExcelFile("Order", 1, 2));
		    Thread.sleep(3000);
		    wu.toExplicitlyWaitTillElementIsVisible(driver, op.getmarkConfirmedBt()).click();
		    op.getorderAlert().click();
		    ShipmentPage sp = new ShipmentPage(driver);
		    try {
		    wu.toExplicitlyWaitTillElementIsVisible(driver, sp.getfullyShippedBt()).click();
		    sp.getalertBt().click();
		    }
		    catch(Exception e) {
		    	wu.elementClickableUsingJs(driver, op.getmarkConfirmedBt());
			    op.getorderAlert().click();
			    wu.toExplicitlyWaitTillElementIsVisible(driver, sp.getfullyShippedBt()).click();
			    sp.getalertBt().click();
		    }
		    wu.elementClickableUsingJs(driver, sp.getcloseBt()); 
		    wu.elementClickableUsingJs(driver, sp.getshippedBt());
		    Thread.sleep(3000);
		    wu.toRefreshPage(driver);
		    Thread.sleep(3000);
		    WebElement shippedel = driver.findElement(By.xpath("//ion-col/div[.='"+exporderTitle+"']"));
		    wu.toExplicitlyWaitTillElementIsVisible(driver, shippedel);
		    Assert.assertEquals(shippedel.isDisplayed(), true,"Order not Shipped");
		    UtilityClassObject.getTest().log(Status.PASS,"Order Shipped Successfully " );
	}

}
