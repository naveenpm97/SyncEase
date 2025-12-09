package orderEase.scm.genericUtility;

import org.testng.annotations.Test;

import orderEase.scm.ObjectRepository.HomePage;
import orderEase.scm.ObjectRepository.LoginPage;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseClass {
	
	public WebDriver driver;
	FileUtility fu = new FileUtility();
	
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("This is Before Suite");
	}
	
	@BeforeClass
	public void beforeClass() throws Throwable {
		
		String Browser = fu.toReadDataFromPropertyFile("browser");
		switch (Browser) {
		case "chrome" : driver = new ChromeDriver();
						break;
		case "edge" : driver = new EdgeDriver();
						break;
		default : driver = new ChromeDriver();
		}
		
		UtilityClassObject.setDriver(driver);
		Reporter.log("Browser Launched Successfully", true);
	
	}

	@BeforeMethod(alwaysRun=true)
	public void beforeMethod() throws Throwable {
		
		LoginPage lp = new LoginPage(driver);
		lp.toLogin();
		Reporter.log("Logged in Successfully", true);
		
	}

	@AfterMethod(alwaysRun=true)
	public void afterMethod() {
		
		HomePage hp = new HomePage(driver);
		hp.toLogout();
		Reporter.log("Logged out Successfully", true);
	
	}

	@AfterClass(alwaysRun=true)
	public void afterClass() {
		Reporter.log("Browser closed Successfully", true);
		driver.quit();
	}

	@AfterSuite(alwaysRun=true)
	public void afterSuite() {
		Reporter.log("This is after Suite");
	}

}
