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
import orderEase.scm.ObjectRepository.ProductsPage;
import orderEase.scm.genericUtility.BaseClass;
import orderEase.scm.genericUtility.FileUtility;
import orderEase.scm.genericUtility.JavaUtility;
import orderEase.scm.genericUtility.UtilityClassObject;
import orderEase.scm.genericUtility.WebDriverUtility;

@Listeners(orderEase.scm.genericUtility.ListenersClassImplementation.class)

public class IT_UpdateProductQuantityAndValidateTest extends BaseClass {

	@Test(groups="smoke")
	public void toUpdateProductQuantityTest() throws Throwable {

		FileUtility fu = new FileUtility();
		WebDriverUtility wu = new WebDriverUtility();
		JavaUtility ju = new JavaUtility();

		

		HomePage hp = new HomePage(driver);
		hp.getProductsBt().click();
		ProductsPage pp = new ProductsPage(driver);

		SearchContext shadowRoot = pp.getMenuIcon().getShadowRoot();
		WebElement menuElement = shadowRoot.findElement(By.cssSelector(".icon-inner"));
		wu.elementClickableUsingJs(driver, menuElement);

		wu.elementClickableUsingJs(driver, pp.getinventoryBt());
		WebElement qtyTx = driver.findElement(By.xpath("//div[contains(text(),'"+fu.toReadDataFromExcelFile("Product", 1, 0)+"')]/parent::datatable-body-cell/following-sibling::datatable-body-cell/descendant::ion-input[@type='number']/descendant::input"));
		String addedQty = fu.toReadDataFromExcelFile("Product", 1, 1);
		wu.elementClickableUsingJs(driver, qtyTx);
		qtyTx.clear();
		qtyTx.sendKeys(addedQty);
		
		wu.toExplicitlyWaitTillElementIsVisible(driver, pp.getsaveQtyBt());
		pp.getsaveQtyBt().click();
		WebElement actQty = driver.findElement(By.xpath("//div[contains(text(),'"+addedQty+"')]"));
		
	    Assert.assertEquals(actQty.getText(),addedQty,"Inventory not updated Successfully");
	    UtilityClassObject.getTest().log(Status.PASS,"Inventory updated Successfully" );
		

	}
}