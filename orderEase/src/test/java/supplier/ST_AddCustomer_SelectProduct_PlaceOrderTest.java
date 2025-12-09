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
import orderEase.scm.ObjectRepository.OrdersPage;
import orderEase.scm.genericUtility.BaseClass;
import orderEase.scm.genericUtility.FileUtility;
import orderEase.scm.genericUtility.JavaUtility;
import orderEase.scm.genericUtility.UtilityClassObject;
import orderEase.scm.genericUtility.WebDriverUtility;


@Listeners(orderEase.scm.genericUtility.ListenersClassImplementation.class)

public class ST_AddCustomer_SelectProduct_PlaceOrderTest extends BaseClass {
	
	@Test(groups={"regression"})
	public void toAddCustomerTest() throws Throwable {
		
		
			FileUtility fu = new FileUtility();
			WebDriverUtility wu = new WebDriverUtility();
		    JavaUtility ju = new JavaUtility();
  
		    HomePage hp = new HomePage(driver);
		    wu.elementClickableUsingJs(driver, hp.getCustomerBt());
		    CustomersPage cp =new CustomersPage(driver);
		    
		    SearchContext shadowRoot = cp.getMenuIcon().getShadowRoot();
		    WebElement menuElement = shadowRoot.findElement(By.cssSelector(".icon-inner"));
		    wu.elementClickableUsingJs(driver, menuElement);
		   
		    cp.getAddCustomers().click();
		    String expCustomerTitle = fu.toReadDataFromExcelFile("Customer", 1, 0)+ju.toGetRandom();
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
		    
		    
		    wu.toExplicitlyWaitTillElementIsVisible(driver, cp.getOrderBt()).click();
		    
		    OrdersPage op = new OrdersPage(driver);
		    
		    wu.elementClickableUsingJs(driver,op.getQtyTx());
		    op.getQtyTx().sendKeys("15");
		    wu.toMoveByAmount(driver);
		    wu.elementClickableUsingJs(driver,op.getOrderImg());
		    wu.elementClickableUsingJs(driver, op.getSubmitBt());
		    String exporderTitle = fu.toReadDataFromExcelFile("Customer", 1, 5)+ju.toGetRandom();
		    op.getorderNameTx().sendKeys(exporderTitle);
		    wu.elementClickableUsingJs(driver, op.getContinueBt());
		    wu.elementClickableUsingJs(driver, op.getshippingSubmitBt());
		    Thread.sleep(3000);
		    wu.toExplicitlyWaitTillElementIsVisible(driver, op.getsubmitAlertBt()).click();
		   
		    hp.getOrdersBt().click();
		    wu.toRefreshPage(driver);
		    Thread.sleep(3000);
		    wu.toRefreshPage(driver);
		    Thread.sleep(3000);
		    
		    WebElement actOrderID =driver.findElement(By.xpath("//div[.='"+exporderTitle+"']"));
		    wu.toExplicitlyWaitTillElementIsVisible(driver, actOrderID);
		    Assert.assertEquals(actOrderID.isDisplayed(), true,"Order not Placed successfully");
		    UtilityClassObject.getTest().log(Status.PASS,"Order Placed successfully" );
		    

	
	}

}
