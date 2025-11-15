package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ElementUtils;

public class SearchPage {
	WebDriver driver;
	ElementUtils elementUtils;
	public SearchPage(WebDriver driver) {
		this.driver=driver;
		elementUtils=new ElementUtils(driver);
		PageFactory.initElements(driver, this);
	}
	
	//@FindBy(linkText="iMac")
	//WebElement existingProductOne;
	
	public boolean isProductDisplayedInSearchField() {
		return elementUtils.isElementDisplayed(noProductMessage);
		
		//return existingProductOne.isDisplayed();
		
	}
	
	@FindBy(xpath="//div[@id='content']/p[2]")
	WebElement noProductMessage;
	
	public String getMessage() {
		return elementUtils.getTextFromElement(noProductMessage);
		//return noProductMessage.getText();
	}
	
	
	//@FindBy(css="img[title='iMac']")
	//WebElement iMacProductImage;
	
	
	
	//public ProductPage clickOnProductImage() {
		//elementUtils.clickOnElement(iMacProductImage);
		
		//return new ProductPage(driver);
	//}

	public ProductPage clickOnProductImage(String productName) {
	    WebElement productImage = driver.findElement(By.cssSelector("img[title='" + productName + "']"));
	    productImage.click();
	    return new ProductPage(driver);
	}


	

}
