package test;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import pages.HomePage;
import pages.SearchPage;
import utils.CommonUtils;

public class Search extends Base {
	public WebDriver driver;
	
	
	
@BeforeMethod
	public void setup() {

	driver=openApplicationURLInTheBrowser();
	homepage=new HomePage(driver);
		
		
		
	}
	@AfterMethod()
	public void teardown() {
		
		
		closeBrowser(driver);
		
	}
	@Test
	(priority=1)
	public void verifyingSearchingExistingProductName() {
		homepage.enterProductIntoSearchBoxField(prop.getProperty("existingProductOne"));
	    searchPage=	homepage.clickOnSearchButton();
		
		
		Assert.assertTrue(searchPage.isProductDisplayedInSearchField());
		
		}
@Test
(priority=2)
	public void verifyingSearchingNonExistingProductName() {
	
	homepage.enterProductIntoSearchBoxField(prop.getProperty("nonExistingProductOne"));
	 searchPage=homepage.clickOnSearchButton();
	
	Assert.assertEquals(searchPage.getMessage(),"There is no product that matches the search criteria.");
	
	
	}
@Test
(priority=3)

	
public void verifyingSearchingWithoutGivingAnyProductName() {
	
	searchPage=homepage.clickOnSearchButton();
	
	
	Assert.assertEquals(searchPage.getMessage(),"There is no product that matches the search criteria.");
	
	
	
	
}
	
	}
