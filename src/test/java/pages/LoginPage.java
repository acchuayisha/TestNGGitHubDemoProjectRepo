package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class LoginPage {
	
	WebDriver driver;
	ElementUtils elementUtils;
	
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		elementUtils=new ElementUtils(driver);
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(id="input-email")
	WebElement emailAddressField;
	@FindBy(id="input-password")
	WebElement passwordField;
	

	@FindBy(xpath="//input[@value='Login']")
	WebElement loginButton;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") 
	WebElement waringMessageField;

	//@FindBy(id="input-email")
	//WebElement emailAddressField;
	
	public void enterEmailAddress(String emailAddressText) {
		elementUtils.enterTextIntoTheElement(emailAddressField, emailAddressText);
		
		//emailAddressField.sendKeys(emailAddressText);
	
	
    }
public void enterPassword(String passwordText) {
	elementUtils.enterTextIntoTheElement(passwordField, passwordText);
		
		//passwordField.sendKeys(passwordText);
	
	
    }
	
	public AccountPage clickOnLoginButton() {
		elementUtils.clickOnElement(loginButton);
		
		//loginButton.click();
		return new AccountPage(driver);
		}
		
		public String getWarningMessage() {
			return elementUtils.getTextFromElement(waringMessageField);
			
			//return waringMessageField.getText();
		}
		
		//combining above 3 codes into one
		public AccountPage loginToApplication(String emailAddressText,String passwordText) {
			
			emailAddressField.sendKeys(emailAddressText);
			passwordField.sendKeys(passwordText);
			clickOnLoginButton();
			return new AccountPage(driver);
			
		}
		
		
	}



