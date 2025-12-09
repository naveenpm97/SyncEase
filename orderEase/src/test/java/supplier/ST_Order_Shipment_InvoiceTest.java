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
import orderEase.scm.ObjectRepository.InvoicePage;
import orderEase.scm.ObjectRepository.OrdersPage;
import orderEase.scm.ObjectRepository.ShipmentPage;
import orderEase.scm.genericUtility.BaseClass;
import orderEase.scm.genericUtility.FileUtility;
import orderEase.scm.genericUtility.JavaUtility;
import orderEase.scm.genericUtility.UtilityClassObject;
import orderEase.scm.genericUtility.WebDriverUtility;

@Listeners(orderEase.scm.genericUtility.ListenersClassImplementation.class)

public class ST_Order_Shipment_InvoiceTest extends BaseClass {
	
	@Test(groups={"regression"})
	public void toOrder_Shipment_InvoiceTest() throws Throwable {
		
		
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
		   
			//wu.toExplicitlyWaitTillElementClickable(driver, op.getmarkConfirmedBt());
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
		   
		    InvoicePage ip = new InvoicePage(driver);
		    wu.toExplicitlyWaitTillElementIsVisible(driver, ip.getoverviewBt()).click();
		    
		   SearchContext shadowhostStatusTx = driver.findElement(By.xpath("//ion-label[.='Change Status To']/following-sibling::ion-select")).getShadowRoot();
		   WebElement statusTx = shadowhostStatusTx.findElement(By.cssSelector("label[id='select-label']"));
		    wu.elementClickableUsingJs(driver, statusTx);
		    wu.elementClickableUsingJs(driver, ip.getinvoiceDp());
		    wu.toExplicitlyWaitTillElementClickable(driver, ip.getupdateBt());
		    ip.getupdateBt().click();
		    wu.toExplicitlyWaitTillElementIsVisible(driver, sp.getcloseBt());
		    wu.elementClickableUsingJs(driver, sp.getcloseBt()); 
		    wu.elementClickableUsingJs(driver, ip.getinvoiceBt());
		    WebElement invoicedel = driver.findElement(By.xpath("//ion-col/div[.='"+exporderTitle+"']"));
		    wu.toExplicitlyWaitTillElementIsVisible(driver, invoicedel);
		    Assert.assertEquals(invoicedel.isDisplayed(), true,"Invoice not generated Successfully");
		    UtilityClassObject.getTest().log(Status.PASS,"Invoice generated Successfully" );
	}

}
