package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class AccountSuccessPage {
	
	
		WebDriver driver;
		ElementUtils elementUtils;
		public AccountSuccessPage(WebDriver driver) {
			this.driver=driver;
			elementUtils=new ElementUtils(driver);
			PageFactory.initElements(driver, this);
		}
		
		
		
		@FindBy(xpath="//*[@id=\"column-right\"]/div/a[13]")
		WebElement logoutoption;
		@FindBy(linkText="Continue")
		WebElement continueButton;
		
		public boolean displayStatusOfLogoutOption() {
			
			
		
		          return elementUtils.isElementDisplayed(logoutoption);
		}
		public AccountPage clickOnContinueButton() {
			elementUtils.clickOnElement(continueButton);
			//continueButton.click();
			return new AccountPage(driver);
			
		}
		
		
		
  }
