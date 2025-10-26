package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class AccountPage {

	
	WebDriver driver;
	ElementUtils elementUtils;
	
	
	public AccountPage(WebDriver driver) {
		this.driver=driver;
		elementUtils=new ElementUtils(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//*[@id=\"content\"]/ul[4]/li/a")
	WebElement subscribeOrUnsubscribeNewsLetter;
	
	public NewsLettersPage selectSubscribeToNewsLetterOption() {
		elementUtils.clickOnElement(subscribeOrUnsubscribeNewsLetter);
		//subscribeOrUnsubscribeNewsLetter.click();
		return new NewsLettersPage(driver);
	}
	
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logoutOption;
	public boolean isUserLoggedIn() {
		return elementUtils.isElementDisplayed(logoutOption);
		 //return logoutOption.isDisplayed();
	}
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[2]/a/i")
	WebElement myAccountDropMenu;
	public void clickOnMyAccountDropMenu() {
		elementUtils.clickOnElement(myAccountDropMenu);
		//myAccountDropMenu.click();
		
		
	}
	
	@FindBy(linkText="Logout")
	WebElement myAccountlogoutOption;
	
	public AccountLogout selectLogoutOption() {
		elementUtils.clickOnElement(logoutOption);
		//myAccountlogoutOption.click();
		return new AccountLogout(driver);
		
	}
	public AccountLogout rightColumnLogoutOption() {
		elementUtils.clickOnElement(logoutOption);
		//logoutOption.click();
		return new AccountLogout(driver);
	}
	
	
}



