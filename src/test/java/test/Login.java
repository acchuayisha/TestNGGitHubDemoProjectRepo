package test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.Base;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;
import utils.CommonUtils;

public class Login extends Base{
	
	public WebDriver driver;
	
	
	@BeforeMethod
	public void setup() {

		driver=openApplicationURLInTheBrowser();
			homepage=new HomePage(driver);
			//homepage.clickOnMyAccountDropMenu();
			//homepage.selectLoginOption();
		loginPage=	homepage.navigateToLoginPage();
			
			
		}
		
		@AfterMethod
		public void teardown() {
			closeBrowser(driver);
			
		}
	
	@Test(priority=1)

	public void VerifyLoginWithValidCredentials() {
		Assert.assertEquals(driver.getTitle(),"Account Login");
				loginPage.enterEmailAddress(prop.getProperty("validEmailOne"));
		loginPage.enterPassword(prop.getProperty("validPassword"));
		
		accountPage=loginPage.clickOnLoginButton();
		//here not using accountpage
				
		//Assert.assertTrue(driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).isDisplayed());
		Assert.assertTrue(accountPage.isUserLoggedIn());
		Assert.assertEquals(driver.getTitle(), "My Account");
		}

	
	
	
	@Test(priority=2)
	public void VerifyLoginWithInValidCredentials()   {
		
		loginPage.enterEmailAddress(CommonUtils.generateBrandEmail());
		loginPage.enterPassword(prop.getProperty("inValidPassword"));
		
		loginPage.clickOnLoginButton();
		
		//Assert.assertEquals(driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText(),"Warning: No match for E-Mail Address and/or Password.");
		Assert.assertEquals(loginPage.getWarningMessage(),"Warning: No match for E-Mail Address and/or Password." );
	}
	   
	
}
