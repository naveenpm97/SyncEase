package orderEase.scm.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orderEase.scm.genericUtility.WebDriverUtility;

public class InvoicePage {
	WebDriverUtility wutil = new WebDriverUtility();
	WebDriver driver;
	public InvoicePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//ion-segment-button[@value='Overview']")
	private WebElement overviewBt ;
	
	@FindBy(xpath="//ion-radio[.=' Invoiced ']")
	private WebElement invoiceDp ;

	@FindBy(xpath="//ion-label[.='Update']")
	private WebElement updateBt ;
	
	@FindBy(xpath="//ion-label[text()='Invoiced ']")
	private WebElement invoiceBt ;
	




	

	public WebElement getoverviewBt() {
		return overviewBt;
	}

	public WebElement getinvoiceDp() {
		return invoiceDp;
	}

	public WebElement getupdateBt() {
		return updateBt;
	}

	public WebElement getinvoiceBt() {
		return invoiceBt;
	}


	
	
	
}
