package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class CartPage {
	
	
	
	WebDriver driver;
	ElementUtils elementUtils;
	public CartPage(WebDriver driver) {
		this.driver=driver;
		elementUtils=new ElementUtils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//body[1]/div[2]/div[2]/div[1]/form[1]/div[1]/table[1]/tbody[1]/tr[1]/td[2]")
	WebElement productName;
	
	
	@FindBy(xpath="//tbody//tr//td[6]")
	WebElement totalPrice;
	
	
	public boolean isProductDisplayed() {
		return elementUtils.isElementDisplayed(productName);
        
    }
	public boolean isTotalPriceDisplayed() {
		return elementUtils.isElementDisplayed(totalPrice);
       
    }

    public String getProductNameText() {
        return productName.getText();
    }
	public String getTotalPriceText() {
		return totalPrice.getText();
		
	}
	

}
