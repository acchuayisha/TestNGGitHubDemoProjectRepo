package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class RegisterPage {
	WebDriver driver;
	ElementUtils elementUtils;
	
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		elementUtils=new ElementUtils(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="input-firstname")
	WebElement firstNameField;
	
	@FindBy(id="input-lastname")
	WebElement lastNameField;
	
	@FindBy(id="input-email")
	WebElement emailField;
	
	@FindBy(id="input-telephone")
	WebElement telephoneField;
	
	@FindBy(id="input-password")
	WebElement passwordField;
	
	@FindBy(id="input-confirm")
	WebElement passwordConfirmField;
	
	@FindBy(name="agree")
	WebElement privacyPolicyField;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement continueButton;
	
	@FindBy(xpath="//*[@id=\"content\"]/form/fieldset[3]/div/div/label[1]")
	WebElement yesNewsLetterOption;
	@FindBy(xpath="//label[normalize-space()='No']")
	WebElement noNewsLetterOption;
	
	public void enterFirstName(String firstNameText) {
		elementUtils.enterTextIntoTheElement(firstNameField, firstNameText);
		
		//firstNameField.sendKeys(firstNameText);
	}
    public void enterLastName(String lastNameText) {
    	elementUtils.enterTextIntoTheElement(lastNameField, lastNameText);
		
    	//lastNameField.sendKeys(lastNameText);
	}
	
    public void enterEmail(String emailText) {
    	elementUtils.enterTextIntoTheElement(emailField, emailText);
		
    	//emailField.sendKeys(emailText);
    	
	}
    public void enterTelephone(String telephoneText) {
    	elementUtils.enterTextIntoTheElement(telephoneField, telephoneText);
		
    	//telephoneField.sendKeys(telephoneText);
    }
   public void enterPassword(String passwordText) {
	   elementUtils.enterTextIntoTheElement(passwordField, passwordText);
		
	   //passwordField.sendKeys(passwordText);
    }	
    
   public void enterConfirmPassword(String passwordText) {
	   elementUtils.enterTextIntoTheElement(passwordConfirmField, passwordText);
		
	   //passwordConfirmField.sendKeys(passwordText);
    }
   
   public void selectPrivacyPolicy() {
	   elementUtils.clickOnElement(privacyPolicyField);
	  // privacyPolicyField.click();
   }
   public AccountSuccessPage clickOnContinueButton() {
	   elementUtils.clickOnElement(continueButton);
	   
	   //continueButton.click();
	   return new AccountSuccessPage(driver);
	   
   }
   
   public void selectYesNewsLetterOption() {
	   elementUtils.clickOnElement(yesNewsLetterOption);
	   //yesNewsLetterOption.click();
   }
   public void SelectNoNewsLetterOption() {
	   elementUtils.clickOnElement(noNewsLetterOption);
	
	//noNewsLetterOption.click();
	
   }
   
   
   
}
