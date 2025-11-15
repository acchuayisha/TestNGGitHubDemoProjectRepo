package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;


	
	
	
	public class ProductPage {
		WebDriver driver;
		ElementUtils elementUtils;
		public ProductPage(WebDriver driver) {
			this.driver=driver;
			elementUtils=new ElementUtils(driver);
			PageFactory.initElements(driver, this);
		}

		
		
		
		
		
		
		
		
		
		
		@FindBy(id="button-cart")
		WebElement addToCartButton;
		
		
		public void clickOnAddToCartButton() {
			elementUtils.clickOnElement(addToCartButton);
			
			//addToCartButton.click();
			
		}
		@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[4]/a/i")
      WebElement addToCartIcon;

		public CartPage clickOnAddToCartIcon() {
			elementUtils.clickOnElement(addToCartIcon);
		
			return new CartPage(driver);
			
		}
		
		
}
