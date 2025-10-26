package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class HomePage {
        
	
		WebDriver driver;
		ElementUtils elementUtils;
		
		
		public HomePage(WebDriver driver) {
			this.driver=driver;
			elementUtils=new ElementUtils(driver);
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath="//span[text()='My Account']")
			
			WebElement MyAccountDropMenu;
		@FindBy(linkText="Register")
			WebElement RegisterOption ;
			
			
		public void clickOnMyAccountDropMenu() {
			elementUtils.clickOnElement(MyAccountDropMenu);
			
		}
		
		
		public RegisterPage clickOnRegisterOption() {
			
			elementUtils.clickOnElement(RegisterOption);
		
		return new RegisterPage(driver);
		
	}
		
		// combine 2 into 1 my acccount dropMenu go to register page
		public RegisterPage navigateToRegisterPage() {
			
			clickOnMyAccountDropMenu();
			return clickOnRegisterOption();
			
		}
		
		
		@FindBy(linkText="Login")
		WebElement loginOption;
		
		
		public LoginPage selectLoginOption() {
		elementUtils.clickOnElement(loginOption);
			//loginOption.click();
			return new LoginPage(driver);
			
		}
		
		public LoginPage navigateToLoginPage() {
			
			clickOnMyAccountDropMenu();
			return selectLoginOption();
			
		}
		
		
		@FindBy(name="search")
		WebElement seacrhBoxField;
		
		
		@FindBy(xpath="//*[@id=\"search\"]/span/button")
		WebElement searchButton;
		
		
		public void enterProductIntoSearchBoxField(String productText) {
			elementUtils.enterTextIntoTheElement(seacrhBoxField, productText);
			
			//seacrhBoxField.sendKeys(productText);
			
		}
		public SearchPage clickOnSearchButton(){
			elementUtils.clickOnElement(searchButton);
			//searchButton.click();
			return new SearchPage(driver);
		}
}

