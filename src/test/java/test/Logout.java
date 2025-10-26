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
import pages.AccountLogout;
import pages.AccountPage;
import pages.HomePage;
import pages.LoginPage;
import utils.CommonUtils;

public class Logout extends Base {
public WebDriver driver;


@BeforeMethod

public void setpup()
{

	driver=openApplicationURLInTheBrowser();
	homepage= new HomePage(driver);



}
@AfterMethod
public void teardown()
{
	
	closeBrowser(driver);
}


@Test(priority=1)
	public void logoutFromMyAccountDropMenuOption() {
	loginPage=homepage.navigateToLoginPage();
accountPage=	loginPage.loginToApplication(prop.getProperty("validEmailOne"), prop.getProperty("validPassword"));
	//loginPage.enterEmailAddress(prop.getProperty("validEmailOne"));
	//loginPage.enterPassword(prop.getProperty("validPassword"));
	//loginPage.clickOnLoginButton();
	accountPage.clickOnMyAccountDropMenu();
accountLogoutPage=	accountPage.selectLogoutOption();
	
	//driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[2]/ul/li[5]/a")).click();
	Assert.assertEquals(driver.getTitle(),"Account Logout");
	accountLogoutPage.clickOnContinueButton();
	//driver.findElement(By.cssSelector(".btn.btn-primary")).click();
	Assert.assertEquals(driver.getTitle(),"Your Store");
	
}
@Test(priority=2)
public void logoutFromRightCornerOption() {
	
	loginPage=homepage.navigateToLoginPage();
	accountPage=loginPage.loginToApplication(prop.getProperty("validEmailOne"), prop.getProperty("validPassword"));
	accountLogoutPage=accountPage.rightColumnLogoutOption();
	//driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
	Assert.assertEquals(driver.getTitle(),"Account Logout");
	accountLogoutPage.clickOnContinueButton();
	Assert.assertEquals(driver.getTitle(),"Your Store");
	
	  }



}
