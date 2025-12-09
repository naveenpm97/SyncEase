package orderEase.scm.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orderEase.scm.genericUtility.WebDriverUtility;

public class HomePage {
	WebDriverUtility wutil = new WebDriverUtility();
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//ion-label[.='Customers']")
	private WebElement customerBt ;
	
	@FindBy(xpath="//ion-label[.='Products']")
	private WebElement productsBt ;

	@FindBy(xpath="//ion-label[.='Orders']")
	private WebElement ordersBt ;
	
	@FindBy(xpath="//ion-label[.='Shipments']")
	private WebElement shipmentsBt ;
	
	@FindBy(xpath="//ion-label[.='Invoices']")
	private WebElement invoicesBt ;
	
	@FindBy(xpath="//ion-label[.='Reports']")
	private WebElement reportsBt ;


	@FindBy(xpath="//ion-title[.='Dashboard']")
	private WebElement dashboardFont ;
	
	@FindBy(xpath="//ion-title[.='Customers']")
	private WebElement customerFont ;

	
	@FindBy(xpath="//ion-title[.='Reports']")
	private WebElement reportFont ;
	
	
	public WebElement getCustomerBt() {
		return customerBt;
	}

	public WebElement getProductsBt() {
		return productsBt;
	}

	public WebElement getOrdersBt() {
		return ordersBt;
	}

	public WebElement getShipmentsBt() {
		return shipmentsBt;
	}

	public WebElement getInvoicesBt() {
		return invoicesBt;
	}

	public WebElement getReportsBt() {
		return reportsBt;
	}
	
	public WebElement getdashboardFont() {
		return dashboardFont;
	}
	
	public WebElement getcustomerFont() {
		return customerFont;
	}
	
	public WebElement getreportFont() {
		return reportFont;
	}

	public void toLogout() {
		SearchContext logouthost = driver.findElement(By.xpath("(//ion-button[@size='large'])[3]")).getShadowRoot();
		WebElement logoutBt =logouthost.findElement(By.cssSelector("button[type='button']"));
		wutil.elementClickableUsingJs(driver, logoutBt);
	}
	
	
}
