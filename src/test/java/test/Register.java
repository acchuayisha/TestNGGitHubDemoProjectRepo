package test;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import pages.AccountPage;
import pages.AccountSuccessPage;
import pages.HomePage;
import pages.NewsLettersPage;
import pages.RegisterPage;
import utils.CommonUtils;



public class Register extends Base{
	public WebDriver driver;
	
	
	@BeforeMethod
	public void setup() {
		
	
		driver=openApplicationURLInTheBrowser();
		homepage=new HomePage(driver);
		registerPage=homepage.navigateToRegisterPage();
		
		
	}
	
	@AfterMethod
	public void teardown() {
		closeBrowser(driver);
		
	}
@Test(priority=1)
	public void verifyRegisterAccountUsingMandatoryFields() {
		// TODO Auto-generated method stub
	
	   
	    registerPage.enterFirstName(prop.getProperty("firstName"));
	//registerPage.enterFirstName(myXLSReader.getCellData("DataSheet", 2, 2));
	    registerPage.enterLastName(prop.getProperty("lastName"));
		registerPage.enterEmail(CommonUtils.generateBrandEmail());
		registerPage.enterTelephone(prop.getProperty("telePhoneNumber"));
		registerPage.enterPassword(prop.getProperty("validPassword"));
	    registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
	    registerPage.selectPrivacyPolicy();
	    accountSuccessPage = registerPage.clickOnContinueButton();	
	   
	    accountSuccessPage.displayStatusOfLogoutOption();
		Assert.assertTrue(accountSuccessPage.displayStatusOfLogoutOption());
		
		Assert.assertEquals(driver.getTitle(),"Your Account Has Been Created!");
	    accountSuccessPage.clickOnContinueButton();
	    Assert.assertEquals(driver.getTitle(),"My Account");
}
@Test(priority=2)
 public void verifyRegisterAccountUsingAllField() {
	
	
    registerPage.enterFirstName(prop.getProperty("firstName"));
    registerPage.enterLastName(prop.getProperty("lastName"));
    registerPage.enterEmail(CommonUtils.generateBrandEmail());
	registerPage.enterTelephone(prop.getProperty("telePhoneNumber"));
	registerPage.enterPassword(prop.getProperty("validPassword"));
    registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
	registerPage.selectYesNewsLetterOption();
	
	registerPage.selectPrivacyPolicy();
   accountSuccessPage= registerPage.clickOnContinueButton();
   
    accountSuccessPage.displayStatusOfLogoutOption();
	Assert.assertTrue(accountSuccessPage.displayStatusOfLogoutOption());
	Assert.assertEquals(driver.getTitle(),"Your Account Has Been Created!");

	accountSuccessPage.clickOnContinueButton();

    
	Assert.assertEquals(driver.getTitle(),"My Account");



}
@Test(priority=3)
public void verifyRegisterAccountSayinYesToNewsLetterField(){
	
	
    registerPage.enterFirstName(prop.getProperty("firstName"));
    registerPage.enterLastName(prop.getProperty("lastName"));
    registerPage.enterEmail(CommonUtils.generateBrandEmail());
	registerPage.enterTelephone(prop.getProperty("telePhoneNumber"));
	registerPage.enterPassword(prop.getProperty("validPassword"));
    registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
    registerPage.selectYesNewsLetterOption();
	
	registerPage.selectPrivacyPolicy();
   accountSuccessPage= registerPage.clickOnContinueButton();
    
     accountPage=accountSuccessPage.clickOnContinueButton();
 
    newsLetterPage=accountPage.selectSubscribeToNewsLetterOption();
	Assert.assertEquals(driver.getTitle(),"Newsletter Subscription");
	
	Assert.assertTrue(newsLetterPage.isYesNewsLetterOption());
	


}
@Test(priority=4)
    public void verifyRegisterAccountSayinNoToNewsLetterField(){
	
    registerPage.enterFirstName(prop.getProperty("firstName"));
    registerPage.enterLastName(prop.getProperty("lastName"));
    registerPage.enterEmail(CommonUtils.generateBrandEmail());
	registerPage.enterTelephone(prop.getProperty("telePhoneNumber"));
	registerPage.enterPassword(prop.getProperty("validPassword"));
    registerPage.enterConfirmPassword(prop.getProperty("validPassword"));
    registerPage.SelectNoNewsLetterOption();
	
	registerPage.selectPrivacyPolicy();
  accountSuccessPage=  registerPage.clickOnContinueButton();
    
   accountPage= accountSuccessPage.clickOnContinueButton();
 
  newsLetterPage=  accountPage.selectSubscribeToNewsLetterOption();
	Assert.assertEquals(driver.getTitle(),"Newsletter Subscription");
	Assert.assertTrue(newsLetterPage.isNoNewsLetterOption());
	
	
	
}






}



