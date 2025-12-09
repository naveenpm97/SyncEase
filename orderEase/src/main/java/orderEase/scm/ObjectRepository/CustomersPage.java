package orderEase.scm.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import orderEase.scm.genericUtility.WebDriverUtility;

public class CustomersPage {
	WebDriverUtility wutil = new WebDriverUtility();
	WebDriver driver;
	public CustomersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//ion-icon[@name='menu']")
	private WebElement menuIcon ;
	
	@FindBy(xpath="//ion-fab-button[@data-desc='Add Customer']")
	private WebElement addCustomers ;

	@FindBy(xpath="//ion-input[@formcontrolname='name']/descendant::input")
	private WebElement companyName ;
	
	@FindBy(xpath="//ion-input[@formcontrolname='contactFirstName']/descendant::input")
	private WebElement contactFirstName ;
	
	@FindBy(xpath="//ion-input[@formcontrolname='contactLastName']/descendant::input")
	private WebElement contactLastName ;
	
	@FindBy(xpath="//ion-input[@formcontrolname='email1']/descendant::input")
	private WebElement contactEmail ;
	
	@FindBy(xpath="//ion-input[@formcontrolname='formattedPhone1']/descendant::input")
	private WebElement contactPhone ;
	
	@FindBy(xpath="//ion-button[.='Next']")
	private WebElement nextBt ;
	
	
	@FindBy(xpath="//ionic-selectable[@formcontrolname='country']/descendant::button")
	private WebElement countrydp ;

	@FindBy(xpath="//ion-item-group[@role='group']/descendant::ion-label[text()=' Canada ']")
	private WebElement choosecountry ;
	
	@FindBy(xpath="//ionic-selectable[@formcontrolname='provState']/descendant::button")
	private WebElement statedp ;
	
	@FindBy(xpath="//ion-item-group[@role='group']/descendant::ion-label[text()=' Ontario ']")
	private WebElement chooseState  ;
	
	@FindBy(xpath="//ion-button[text()=' Submit']")
	private WebElement submitBt ;
	

	@FindBy(xpath="//ion-button[.=' Order ']")
	private WebElement orderBt ;
	
	@FindBy(xpath="//div/ion-label")
	private WebElement customerTitle ;
	
	public WebElement getMenuIcon() {
		return menuIcon;
	}

	public WebElement getAddCustomers() {
		return addCustomers;
	}

	public WebElement getCompanyName() {
		return companyName;
	}

	public WebElement getContactFirstName() {
		return contactFirstName;
	}

	public WebElement getContactLastName() {
		return contactLastName;
	}
	
	public WebElement getContactEmail(){
		return contactEmail;
	}
	
	public WebElement getContactPhone() {
		return contactPhone;
	}
	
	public WebElement getNextBt() {
		return nextBt;
	}
	
	public WebElement getCountrydp() {
		return countrydp;
	}
	
	public WebElement getChoosecountry() {
		return choosecountry;
	}
	
	public WebElement getStatedp() {
		return statedp;
	}
	
	public WebElement getChooseState() {
		return chooseState;
	}
	
	public WebElement getSubmitBt() {
		return submitBt;
	}
	
	public WebElement getOrderBt() {
		return orderBt;
	}
	
	public WebElement getCustomerTitle() {
		return customerTitle;
	}


	
}
