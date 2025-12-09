package orderEase.scm.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orderEase.scm.genericUtility.WebDriverUtility;

public class ProductsPage {
	WebDriverUtility wutil = new WebDriverUtility();
	WebDriver driver;
	public ProductsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[.='Drilling Machine']")
	private WebElement drillProduct ;
	
	@FindBy(xpath="//ion-icon[@name='menu']")
	private WebElement menuIcon ;
	
	@FindBy(xpath="(//input[@type='number'])[1]")
	private WebElement qtyTx ;

	@FindBy(xpath="//span/ion-icon[@role='img']")
	private WebElement orderImg ;
	
	@FindBy(xpath="(//ion-col/ion-button)[4]")
	private WebElement submitBt ;
	
	@FindBy(xpath="//span[.='Continue']")
	private WebElement continueBt ;
	
	@FindBy(xpath="//span[.='Submit']")
	private WebElement shippingSubmitBt ;
	
	@FindBy(xpath="//span[.='Submit and Done']")
	private WebElement submitAlertBt ;
	
	
	@FindBy(xpath="//ion-label[.='Order Name']/following-sibling::ion-input/descendant::input")
	private WebElement orderNameTx ;
	
	@FindBy(xpath="//ion-fab-button[@data-desc='Inventory']")
	private WebElement inventoryBt ;
	
	@FindBy(xpath="//ion-button[.=' Save Quantity Updates ']")
	private WebElement saveQtyBt ;
	
	public WebElement getinventoryBt() {
		return inventoryBt;
	}
	
	public WebElement getsaveQtyBt() {
		return saveQtyBt;
	}
	
	public WebElement getMenuIcon() {
		return menuIcon;
	}
	
	public WebElement getdrillProduct() {
		return drillProduct;
	}

	public WebElement getQtyTx() {
		return qtyTx;
	}

	public WebElement getOrderImg() {
		return orderImg;
	}

	public WebElement getContinueBt() {
		return continueBt;
	}

	public WebElement getshippingSubmitBt() {
		return shippingSubmitBt;
	}
	
	public WebElement getsubmitAlertBt(){
		return submitAlertBt;
	}
	
	public WebElement getSubmitBt() {
		return submitBt;
	}
	

	public WebElement getorderNameTx() {
		return orderNameTx;
	}

	
}
