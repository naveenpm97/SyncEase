package orderEase.scm.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orderEase.scm.genericUtility.WebDriverUtility;

public class ShipmentPage {
	WebDriverUtility wutil = new WebDriverUtility();
	WebDriver driver;
	public ShipmentPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//ion-label[.='Mark as Fully Shipped']")
	private WebElement fullyShippedBt ;
	
	@FindBy(xpath="//span[.='Yes']")
	private WebElement alertBt ;

	@FindBy(xpath="//ion-toolbar/ion-buttons/ion-button/ion-label[.='Close']")
	private WebElement closeBt ;
	
	@FindBy(xpath="//ion-label[text()='Shipped ']")
	private WebElement shippedBt ;
	




	

	public WebElement getfullyShippedBt() {
		return fullyShippedBt;
	}

	public WebElement getalertBt() {
		return alertBt;
	}

	public WebElement getcloseBt() {
		return closeBt;
	}

	public WebElement getshippedBt() {
		return shippedBt;
	}


	
	
	
}
